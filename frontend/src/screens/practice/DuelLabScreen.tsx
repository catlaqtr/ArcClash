import { useMemo, useState } from 'react';

import { ApiError } from '../../api/errors';
import type {
  DevelopmentPack,
  DuelLabHistoryDuel,
  DuelLabRequest,
  DuelLabResult,
  PlayerSide,
  Stance,
} from '../../api/practiceSchemas';
import type { SynergyInfo } from '../../api/schemas';
import { useServices } from '../../app/servicesContext';
import { useDevelopmentContent } from '../../app/useContent';
import { Notice } from '../../components/Notice';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import { STANCE_LABEL, STANCES } from '../../components/stances';
import { StatusPanel } from '../../components/StatusPanel';
import { DuelStage } from '../../duel/DuelStage';
import page from '../page.module.css';
import styles from './DuelLab.module.css';

/*
 * `/practice/duel-lab` (E4, expansion specification 13.3): configure one duel (both fighters,
 * stances, optional magic, the event, both drafted rosters, earlier duels of the set, the priority
 * marker and a seed) and resolve it on the server's real contract-v3 engine. Nothing is stored or
 * counted. The server validates every input exactly as in real play; this screen computes nothing.
 */

type Calculation = DuelLabResult['playerOne'];

const SIDES: readonly PlayerSide[] = ['PLAYER_ONE', 'PLAYER_TWO'];
const SIDE_NAME: Record<PlayerSide, string> = {
  PLAYER_ONE: 'Player one',
  PLAYER_TWO: 'Player two',
};

interface SideForm {
  readonly roster: readonly string[];
  readonly fighterId: string;
  readonly stance: Stance;
  readonly magicId: string;
}

interface LabForm {
  readonly pack: string;
  readonly eventId: string;
  readonly priorityHolder: PlayerSide;
  readonly seed: string;
  readonly sides: Readonly<Record<PlayerSide, SideForm>>;
  readonly history: readonly DuelLabHistoryDuel[];
}

function initialForm(pack: DevelopmentPack): LabForm {
  const ids = pack.characters.map((c) => c.id);
  const one = ids.slice(0, 5);
  const two = ids.slice(5, 10);
  return {
    pack: pack.id,
    eventId: pack.events[0]?.id ?? '',
    priorityHolder: 'PLAYER_ONE',
    seed: '1',
    sides: {
      PLAYER_ONE: { roster: one, fighterId: one[0] ?? '', stance: 'ATTACK', magicId: '' },
      PLAYER_TWO: { roster: two, fighterId: two[0] ?? '', stance: 'DEFENSE', magicId: '' },
    },
    history: [],
  };
}

function requestOf(form: LabForm): DuelLabRequest {
  const side = (s: SideForm) => ({
    roster: s.roster,
    fighterId: s.fighterId,
    stance: s.stance,
    ...(s.magicId === '' ? {} : { magicId: s.magicId }),
  });
  const seed = form.seed.trim();
  return {
    ruleset: form.pack,
    ...(seed === '' ? {} : { seed: Number(seed) }),
    eventId: form.eventId,
    priorityHolder: form.priorityHolder,
    playerOne: side(form.sides.PLAYER_ONE),
    playerTwo: side(form.sides.PLAYER_TWO),
    history: form.history,
  };
}

export function DuelLabScreen() {
  const content = useDevelopmentContent();
  if (content.data === undefined) {
    return (
      <StatusPanel tone="loading" title="Opening the Duel Lab…">
        <p>Loading the development content.</p>
      </StatusPanel>
    );
  }
  const packs = content.data?.packs ?? [];
  const first = packs[0];
  if (first === undefined) {
    return (
      <StatusPanel
        tone="warning"
        title="The Duel Lab needs local development content"
        actions={
          <PlaqueLink to="/" variant="primary">
            Main menu
          </PlaqueLink>
        }
      >
        <p>
          The Duel Lab runs on development rulesets, which this server has switched off. Start the
          backend with <code>ARCCLASH_DEVELOPMENT_CONTENT_ENABLED=true</code> (the local Docker
          setup does this) to use it.
        </p>
      </StatusPanel>
    );
  }
  return <DuelLab packs={packs} initial={first} />;
}

function DuelLab({
  packs,
  initial,
}: {
  packs: readonly DevelopmentPack[];
  initial: DevelopmentPack;
}) {
  const services = useServices();
  const [form, setForm] = useState<LabForm>(() => initialForm(initial));
  const [result, setResult] = useState<DuelLabResult | null>(null);
  const [error, setError] = useState<string | null>(null);
  const [busy, setBusy] = useState(false);
  const [run, setRun] = useState(0);

  const pack = packs.find((p) => p.id === form.pack) ?? initial;
  const character = useMemo(() => new Map(pack.characters.map((c) => [c.id, c])), [pack]);
  const nameOf = (id: string) => character.get(id)?.name ?? id;

  const setSide = (side: PlayerSide, patch: Partial<SideForm>) => {
    setForm((f) => ({ ...f, sides: { ...f.sides, [side]: { ...f.sides[side], ...patch } } }));
  };

  const resolve = async (override?: Partial<LabForm>) => {
    const next = { ...form, ...override };
    setForm(next);
    setBusy(true);
    setError(null);
    try {
      const answer = await services.api.duelLab?.(requestOf(next));
      if (answer === undefined) {
        throw new Error('The Duel Lab is not available in this client.');
      }
      setResult(answer);
      setForm((f) => ({ ...f, seed: answer.seed.toString() }));
      setRun((r) => r + 1);
    } catch (failure) {
      setResult(null);
      setError(
        failure instanceof ApiError
          ? failure.message
          : 'The duel could not be resolved. Check that the backend is running.',
      );
    } finally {
      setBusy(false);
    }
  };

  const historyPlayed = (side: PlayerSide) =>
    form.history.map((d) =>
      side === 'PLAYER_ONE' ? d.playerOne.fighterId : d.playerTwo.fighterId,
    );

  return (
    <div className={page.scene}>
      <header className={page.header}>
        <p className={page.eyebrow}>Practice · Duel Lab</p>
        <h1 className={page.title}>Duel Lab</h1>
        <p className={page.lede}>
          Set up one duel and resolve it on the server&apos;s real engine. Nothing is stored, and
          nothing counts towards any match or statistic.
        </p>
      </header>
      <p className={styles.fixture} role="note">
        <strong>Development fixtures:</strong> {pack.label}. {pack.description} These are
        provisional test cards, not final game content.
      </p>

      <form
        className={styles.form}
        aria-label="Duel setup"
        onSubmit={(event) => {
          event.preventDefault();
          void resolve();
        }}
      >
        <fieldset className={styles.group}>
          <legend className={page.sectionTitle}>Duel</legend>
          {packs.length > 1 && (
            <label className={styles.field}>
              Development pack
              <select
                value={form.pack}
                onChange={(e) => {
                  const chosen = packs.find((p) => p.id === e.target.value);
                  if (chosen !== undefined) {
                    setForm(initialForm(chosen));
                    setResult(null);
                  }
                }}
              >
                {packs.map((p) => (
                  <option key={p.id} value={p.id}>
                    {p.label}
                  </option>
                ))}
              </select>
            </label>
          )}
          <label className={styles.field}>
            Battlefield event
            <select
              value={form.eventId}
              onChange={(e) => {
                setForm((f) => ({ ...f, eventId: e.target.value }));
              }}
            >
              {pack.events.map((ev) => (
                <option key={ev.id} value={ev.id}>
                  {ev.name}
                </option>
              ))}
            </select>
          </label>
          <p className={page.caption}>
            {pack.events.find((e) => e.id === form.eventId)?.description}
          </p>
          <label className={styles.field}>
            Priority marker
            <select
              value={form.priorityHolder}
              onChange={(e) => {
                setForm((f) => ({ ...f, priorityHolder: e.target.value as PlayerSide }));
              }}
            >
              {SIDES.map((s) => (
                <option key={s} value={s}>
                  {SIDE_NAME[s]}
                </option>
              ))}
            </select>
          </label>
          <label className={styles.field}>
            Random seed
            <input
              inputMode="numeric"
              pattern="[0-9]*"
              value={form.seed}
              aria-describedby="seed-help"
              onChange={(e) => {
                setForm((f) => ({ ...f, seed: e.target.value.replace(/[^0-9]/g, '') }));
              }}
            />
          </label>
          <p id="seed-help" className={page.caption}>
            The same setup and seed always give the same duel. Leave empty for a new seed.
          </p>
        </fieldset>

        {SIDES.map((side) => {
          const s = form.sides[side];
          const played = historyPlayed(side);
          return (
            <fieldset key={side} className={styles.group}>
              <legend className={page.sectionTitle}>{SIDE_NAME[side]}</legend>
              <fieldset className={styles.roster}>
                <legend className={styles.fieldLabel}>
                  Drafted roster ({s.roster.length.toString()}/5)
                </legend>
                <ul className={styles.checks}>
                  {pack.characters.map((c) => {
                    const checked = s.roster.includes(c.id);
                    return (
                      <li key={c.id}>
                        <label>
                          <input
                            type="checkbox"
                            checked={checked}
                            disabled={!checked && s.roster.length >= 5}
                            onChange={() => {
                              const roster = checked
                                ? s.roster.filter((id) => id !== c.id)
                                : [...s.roster, c.id];
                              setSide(side, {
                                roster,
                                fighterId: roster.includes(s.fighterId)
                                  ? s.fighterId
                                  : (roster[0] ?? ''),
                              });
                            }}
                          />{' '}
                          {c.name} <span className={styles.meta}>{c.factions.join(' · ')}</span>
                        </label>
                      </li>
                    );
                  })}
                </ul>
              </fieldset>
              <label className={styles.field}>
                Fighter
                <select
                  value={s.fighterId}
                  onChange={(e) => {
                    setSide(side, { fighterId: e.target.value });
                  }}
                >
                  {s.roster.map((id) => (
                    <option key={id} value={id}>
                      {nameOf(id)}
                      {played.includes(id) ? ' (already fought)' : ''}
                    </option>
                  ))}
                </select>
              </label>
              {character.get(s.fighterId)?.ability != null && (
                <p className={page.caption}>
                  <strong>{character.get(s.fighterId)?.ability?.name}:</strong>{' '}
                  {character.get(s.fighterId)?.ability?.rulesText}
                </p>
              )}
              <label className={styles.field}>
                Stance
                <select
                  value={s.stance}
                  onChange={(e) => {
                    setSide(side, { stance: e.target.value as Stance });
                  }}
                >
                  {STANCES.map((st) => (
                    <option key={st} value={st}>
                      {STANCE_LABEL[st]}
                    </option>
                  ))}
                </select>
              </label>
              <label className={styles.field}>
                Magic
                <select
                  value={s.magicId}
                  onChange={(e) => {
                    setSide(side, { magicId: e.target.value });
                  }}
                >
                  <option value="">None</option>
                  {pack.magic.map((m) => (
                    <option key={m.id} value={m.id}>
                      {m.name}
                      {m.faction != null ? ` (${m.faction} only)` : ''}
                    </option>
                  ))}
                </select>
              </label>
              {s.magicId !== '' && (
                <p className={page.caption}>
                  {pack.magic.find((m) => m.id === s.magicId)?.description}
                </p>
              )}
            </fieldset>
          );
        })}

        <fieldset className={`${styles.group} ${styles.wide}`}>
          <legend className={page.sectionTitle}>Earlier duels this set</legend>
          <p className={page.caption}>
            The set score, battle-order synergies and the fighters already used follow from these.
            Score before this duel:{' '}
            {form.history.filter((d) => d.winner === 'PLAYER_ONE').length.toString()} –{' '}
            {form.history.filter((d) => d.winner === 'PLAYER_TWO').length.toString()}.
          </p>
          <ol className={styles.history}>
            {form.history.map((duel, index) => (
              <li key={index} className={styles.historyRow}>
                <span className={styles.fieldLabel}>Duel {(index + 1).toString()}</span>
                {SIDES.map((side) => {
                  const entry = side === 'PLAYER_ONE' ? duel.playerOne : duel.playerTwo;
                  const key = side === 'PLAYER_ONE' ? 'playerOne' : 'playerTwo';
                  const update = (patch: Partial<typeof entry>) => {
                    setForm((f) => ({
                      ...f,
                      history: f.history.map((d, i) =>
                        i === index ? { ...d, [key]: { ...entry, ...patch } } : d,
                      ),
                    }));
                  };
                  return (
                    <span key={side} className={styles.historySide}>
                      <label className={styles.field}>
                        {SIDE_NAME[side]} fighter
                        <select
                          value={entry.fighterId}
                          onChange={(e) => {
                            update({ fighterId: e.target.value });
                          }}
                        >
                          {form.sides[side].roster.map((id) => (
                            <option key={id} value={id}>
                              {nameOf(id)}
                            </option>
                          ))}
                        </select>
                      </label>
                      <label className={styles.field}>
                        final stance
                        <select
                          value={entry.finalStance}
                          onChange={(e) => {
                            update({ finalStance: e.target.value as Stance });
                          }}
                        >
                          {STANCES.map((st) => (
                            <option key={st} value={st}>
                              {STANCE_LABEL[st]}
                            </option>
                          ))}
                        </select>
                      </label>
                    </span>
                  );
                })}
                <label className={styles.field}>
                  Winner
                  <select
                    value={duel.winner}
                    onChange={(e) => {
                      setForm((f) => ({
                        ...f,
                        history: f.history.map((d, i) =>
                          i === index ? { ...d, winner: e.target.value as PlayerSide } : d,
                        ),
                      }));
                    }}
                  >
                    {SIDES.map((s) => (
                      <option key={s} value={s}>
                        {SIDE_NAME[s]}
                      </option>
                    ))}
                  </select>
                </label>
                <button
                  type="button"
                  className={styles.linkButton}
                  onClick={() => {
                    setForm((f) => ({ ...f, history: f.history.filter((_, i) => i !== index) }));
                  }}
                >
                  Remove duel {(index + 1).toString()}
                </button>
              </li>
            ))}
          </ol>
          <button
            type="button"
            className={styles.linkButton}
            disabled={form.history.length >= 4}
            onClick={() => {
              setForm((f) => ({
                ...f,
                history: [
                  ...f.history,
                  {
                    winner: 'PLAYER_ONE',
                    playerOne: {
                      fighterId: f.sides.PLAYER_ONE.roster.at(-1 - f.history.length) ?? '',
                      finalStance: 'SPEED',
                    },
                    playerTwo: {
                      fighterId: f.sides.PLAYER_TWO.roster.at(-1 - f.history.length) ?? '',
                      finalStance: 'DEFENSE',
                    },
                  },
                ],
              }));
            }}
          >
            Add an earlier duel
          </button>
        </fieldset>

        <div className={`${styles.actions} ${styles.wide}`}>
          <PlaqueButton
            type="submit"
            variant="primary"
            disabled={busy}
            aria-busy={busy || undefined}
          >
            {busy ? 'Resolving…' : 'Resolve duel'}
          </PlaqueButton>
          <PlaqueButton
            type="button"
            disabled={busy}
            onClick={() => {
              void resolve({ seed: '' });
            }}
          >
            Resolve with a new seed
          </PlaqueButton>
        </div>
      </form>

      {error !== null && (
        <Notice
          tone="warning"
          onDismiss={() => {
            setError(null);
          }}
        >
          {error}
        </Notice>
      )}

      {result !== null && (
        <section className={styles.result} aria-labelledby="lab-result-title">
          <h2 id="lab-result-title" className={page.sectionTitle}>
            Result · duel {result.duelNumber.toString()} · seed {result.seed.toString()}
          </h2>
          <p className={page.caption} data-testid="lab-summary">
            {SIDE_NAME[result.duel.winner]} wins {result.duel.playerOne.finalPower.toString()} to{' '}
            {result.duel.playerTwo.finalPower.toString()}
            {result.duel.tieBreak !== 'NONE'
              ? ` (tie broken by ${result.duel.tieBreak.toLowerCase().replaceAll('_', ' ')})`
              : ''}
            . Score before the duel {result.playerOneWins.toString()} –{' '}
            {result.playerTwoWins.toString()}.
          </p>
          <DuelStage key={run} duel={result.duel} you="PLAYER_ONE" opponentLabel="Player two" />
          <table className={styles.calc}>
            <caption className={page.caption}>Final calculation (from the server)</caption>
            <thead>
              <tr>
                <th scope="col">Value</th>
                <th scope="col">Player one</th>
                <th scope="col">Player two</th>
              </tr>
            </thead>
            <tbody>
              {(
                [
                  [
                    'Base ATK / DEF / SPD',
                    (c) =>
                      `${c.baseStats.attack.toString()} / ${c.baseStats.defense.toString()} / ${c.baseStats.speed.toString()}`,
                  ],
                  [
                    'Final ATK / DEF / SPD',
                    (c) =>
                      `${c.finalStats.attack.toString()} / ${c.finalStats.defense.toString()} / ${c.finalStats.speed.toString()}`,
                  ],
                  [
                    'Stance (chosen → final)',
                    (c) => `${STANCE_LABEL[c.submittedStance]} → ${STANCE_LABEL[c.finalStance]}`,
                  ],
                  ['Stat total', (c) => c.baseTotal.toString()],
                  ['Stance stat again', (c) => c.stanceStatValue.toString()],
                  [
                    'Counter bonus',
                    (c) => (c.counterBonusCancelled ? 'cancelled' : c.counterBonus.toString()),
                  ],
                  ['Direct modifiers', (c) => c.directPowerModifier.toString()],
                  ['Duel Power', (c) => c.power.toString()],
                ] as readonly (readonly [string, (c: Calculation) => string])[]
              ).map(([labelText, value]) => (
                <tr key={labelText}>
                  <th scope="row">{labelText}</th>
                  <td>{value(result.playerOne)}</td>
                  <td>{value(result.playerTwo)}</td>
                </tr>
              ))}
              <tr>
                <th scope="row">Synergies selected</th>
                {[result.playerOneSynergies, result.playerTwoSynergies].map((s, i) => (
                  <td key={i}>
                    {[s.tier, s.partnership, s.battleOrder]
                      .filter((x): x is SynergyInfo => x != null)
                      .map((x) => x.name)
                      .join(', ') || 'none'}
                    {s.replacedPair != null ? ` (replaces ${s.replacedPair.name})` : ''}
                  </td>
                ))}
              </tr>
            </tbody>
          </table>
        </section>
      )}
    </div>
  );
}
