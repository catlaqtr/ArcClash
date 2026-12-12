import type { Collection, DeckAnalysisResponse } from '../../api/deckSchemas';
import { FactionEmblem } from '../../art/FactionEmblem';
import { withArticle } from '../../art/factions';
import { categoryLabel } from '../../decks/filters';
import { percent } from './deckUi';
import styles from './Decks.module.css';

const STAT_NAMES: Record<string, string> = {
  ATTACK: 'Attack',
  DEFENSE: 'Defense',
  SPEED: 'Speed',
  TOTAL: 'Total',
};

const MAGIC_STATUS: Record<string, string> = {
  UNIVERSAL: 'Universal',
  USABLE: 'Usable',
  RARE: 'Rarely usable',
  UNUSABLE: 'Unusable',
};

/**
 * The server's analysis of the deck (spec 14). Synergies here are potential: whether one applies
 * depends on the five fighters drafted in a set and the order they are played.
 */
export function AnalysisPanel({
  collection,
  result,
  loading,
  failed,
}: {
  collection: Collection;
  result: DeckAnalysisResponse | undefined;
  loading: boolean;
  failed: boolean;
}) {
  if (result === undefined) {
    return (
      <section className={styles.analysis} aria-labelledby="analysis-title" aria-busy={loading}>
        <h2 id="analysis-title" className={styles.panelTitle}>
          Analysis
        </h2>
        <p role={failed ? 'alert' : 'status'}>
          {failed
            ? 'The analysis could not be loaded. It will retry when you edit the deck.'
            : 'Analysing the deck…'}
        </p>
      </section>
    );
  }
  const a = result.analysis;
  const synergy = (id: string) => collection.synergies.find((s) => s.id === id);
  const magicName = (id: string) => collection.magic.find((m) => m.id === id)?.name ?? id;
  const maxFaction = Math.max(1, ...a.factions.map((f) => f.characters));
  const samePairs = a.pairs.filter((p) => p.sameFaction);
  const crossPairs = a.pairs.filter((p) => !p.sameFaction);

  return (
    <section className={styles.analysis} aria-labelledby="analysis-title" aria-busy={loading}>
      <h2 id="analysis-title" className={styles.panelTitle}>
        Analysis
      </h2>
      {(loading || failed) && (
        <p className={styles.caption} role={failed ? 'alert' : 'status'}>
          {failed
            ? 'The analysis could not be updated: it shows the deck as it was before your last change.'
            : 'Updating for your latest change…'}
        </p>
      )}

      <h3 className={styles.listTitle}>Factions</h3>
      {a.factions.length === 0 ? (
        <p className={styles.caption}>No cards yet.</p>
      ) : (
        <ul className={styles.bars}>
          {a.factions.map((f) => (
            <li key={f.faction} className={styles.bar}>
              <span className={styles.barLabel}>
                <FactionEmblem faction={f.faction} size="1em" />
                {f.faction}
              </span>
              <span className={styles.barTrack} aria-hidden="true">
                <span
                  className={styles.barFill}
                  style={{ width: `${String((f.characters / maxFaction) * 100)}%` }}
                />
              </span>
              <span className={styles.barValue}>
                {f.characters} character{f.characters === 1 ? '' : 's'}
                {f.magic > 0 && `, ${String(f.magic)} magic`}
              </span>
            </li>
          ))}
        </ul>
      )}

      <h3 className={styles.listTitle}>Stats</h3>
      <dl className={styles.averages}>
        <div>
          <dt>Average ATK</dt>
          <dd>{a.stats.averageAttack}</dd>
        </div>
        <div>
          <dt>Average DEF</dt>
          <dd>{a.stats.averageDefense}</dd>
        </div>
        <div>
          <dt>Average SPD</dt>
          <dd>{a.stats.averageSpeed}</dd>
        </div>
        <div>
          <dt>Average total</dt>
          <dd>{a.stats.averageTotal}</dd>
        </div>
      </dl>
      {a.characterCount > 0 &&
        a.stats.distribution.map((d) => {
          const max = Math.max(1, ...d.values.map((v) => v.count));
          return (
            <figure key={d.stat} className={styles.histogram}>
              <figcaption>{STAT_NAMES[d.stat] ?? d.stat} distribution</figcaption>
              <ul aria-label={`${STAT_NAMES[d.stat] ?? d.stat}: characters per value`}>
                {d.values.map((v) => (
                  <li key={v.value} title={`${String(v.count)} with ${String(v.value)}`}>
                    <span
                      className={styles.histBar}
                      style={{ height: `${String((v.count / max) * 100)}%` }}
                      aria-hidden="true"
                    />
                    <span className={styles.histValue}>{v.value}</span>
                    <span className="visually-hidden">: {v.count} characters</span>
                  </li>
                ))}
              </ul>
            </figure>
          );
        })}

      <h3 className={styles.listTitle}>Ability categories</h3>
      {a.abilityCategories.length === 0 ? (
        <p className={styles.caption}>No abilities yet.</p>
      ) : (
        <ul className={styles.tags}>
          {a.abilityCategories.map((c) => (
            <li key={c.category}>
              {categoryLabel(c.category)} <strong>{c.count}</strong>
            </li>
          ))}
        </ul>
      )}

      <div className={styles.potential} role="note">
        <strong>Potential synergies, not active ones.</strong> Each set you draft five of your
        characters; only the roster you draft and the order you play your fighters decide which
        synergy applies.
      </div>

      <SynergyList
        title="Roster tiers"
        empty="No faction can reach a tier with this deck."
        items={a.tiers.map((t) => ({
          id: t.synergyId,
          label: `${t.faction} tier ${t.tier}`,
          note: `${t.minimumCount === t.maximumCount ? `exactly ${String(t.minimumCount)}` : `${String(t.minimumCount)}–${String(t.maximumCount)}`} drafted ${t.faction}; ${String(t.deckCount)} in the deck`,
          rules: synergy(t.synergyId)?.rulesText,
          name: synergy(t.synergyId)?.name,
        }))}
      />
      <SynergyList
        title="Cross-faction partnerships"
        empty="No partnership: it needs two drafted fighters of each of two partner factions."
        items={a.partnerships.map((p) => ({
          id: p.synergyId,
          label: `${p.first} + ${p.second}`,
          note: `for your ${p.beneficiary} fighters`,
          rules: synergy(p.synergyId)?.rulesText,
          name: synergy(p.synergyId)?.name,
        }))}
      />
      <SynergyList
        title="Same-faction battle-order pairs"
        empty="None: a same-faction pair needs two characters of the faction."
        items={samePairs.map((p) => ({
          id: p.synergyId,
          label: `${p.from} → ${p.to}`,
          note: 'when your previous fighter of the set was the same faction',
          rules: synergy(p.synergyId)?.rulesText,
          name: synergy(p.synergyId)?.name,
        }))}
      />
      <SynergyList
        title="Cross-faction battle-order pairs (directed)"
        empty="None with this deck's factions."
        items={crossPairs.map((p) => ({
          id: p.synergyId,
          label: `${p.from} → ${p.to}`,
          note: `${withArticle(p.to)} fighter after ${withArticle(p.from)} fighter`,
          rules: synergy(p.synergyId)?.rulesText,
          name: synergy(p.synergyId)?.name,
        }))}
      />
      <SynergyList
        title="Three-fighter chains"
        empty="None with this deck's factions."
        items={a.chains.map((c) => ({
          id: c.synergyId,
          label: `${c.first} → ${c.second} → ${c.third}`,
          note: `replaces the ${c.second} → ${c.third} pair`,
          rules: synergy(c.synergyId)?.rulesText,
          name: synergy(c.synergyId)?.name,
        }))}
      />

      <h3 className={styles.listTitle}>Magic compatibility</h3>
      {a.magic.length === 0 ? (
        <p className={styles.caption}>No magic yet.</p>
      ) : (
        <ul className={styles.rows}>
          {a.magic.map((m) => (
            <li key={m.magicId} className={styles.row} data-status={m.status}>
              <span className={styles.rowName}>{magicName(m.magicId)}</span>
              <span className={styles.rowMeta}>
                {m.faction == null
                  ? 'Any fighter'
                  : `${String(m.eligibleCharacters)} ${m.faction} in the deck${m.offeredChance == null ? '' : ` · offered in ${percent(m.offeredChance)} of sets`}`}
              </span>
              <span className={styles.statusTag} data-status={m.status}>
                {MAGIC_STATUS[m.status]}
              </span>
            </li>
          ))}
        </ul>
      )}
    </section>
  );
}

function SynergyList({
  title,
  empty,
  items,
}: {
  title: string;
  empty: string;
  items: { id: string; label: string; note: string; rules?: string; name?: string }[];
}) {
  return (
    <>
      <h3 className={styles.listTitle}>
        {title} <span className={styles.count}>{items.length}</span>
      </h3>
      {items.length === 0 ? (
        <p className={styles.caption}>{empty}</p>
      ) : (
        <ul className={styles.synergies}>
          {items.map((item) => (
            <li key={item.id}>
              <details>
                <summary>
                  <span className={styles.synergyLabel}>{item.label}</span>
                  {item.name !== undefined && (
                    <span className={styles.synergyName}>{item.name}</span>
                  )}
                  <span className={styles.synergyNote}>{item.note}</span>
                </summary>
                <p>{item.rules ?? 'Rules text unavailable.'}</p>
              </details>
            </li>
          ))}
        </ul>
      )}
    </>
  );
}
