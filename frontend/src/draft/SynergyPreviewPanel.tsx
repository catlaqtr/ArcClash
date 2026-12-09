import type { SynergyInfo, SynergyPreview } from '../api/schemas';
import { FactionEmblem } from '../art/FactionEmblem';
import page from '../screens/page.module.css';
import styles from './Draft.module.css';

/*
 * The contract-v3 synergy preview (expansion specification 9.4, 10), exactly as the server reports
 * it from your own roster and your own duels of this set. The opponent's roster and synergies are
 * never part of it; theirs appear only in resolved duels, where they applied.
 */

const STRUCTURE: Record<SynergyInfo['structure'], string> = {
  FACTION_TIER: 'Faction tier',
  PARTNERSHIP: 'Partnership',
  PAIR: 'Battle-order pair',
  CHAIN: 'Three-fighter chain',
};

function Rule({ synergy }: { synergy: SynergyInfo }) {
  return (
    <span className={page.caption}>
      <strong>{synergy.name}</strong> · {STRUCTURE[synergy.structure]}. {synergy.rulesText}
    </span>
  );
}

export function SynergyPreviewPanel({
  preview,
  fighterName,
}: {
  preview: SynergyPreview | null | undefined;
  /** The name of one of your own drafted characters. */
  fighterName?: (characterId: string) => string;
}) {
  if (preview == null) {
    return null;
  }
  const name = fighterName ?? ((id: string) => id);
  return (
    <section className={styles.synergies} aria-labelledby="synergy-preview-title">
      <h2 id="synergy-preview-title" className={styles.panelTitle}>
        Your synergies
      </h2>
      <p className={page.caption}>
        From your own drafted roster and your own duels this set. The opponent never sees this.
      </p>

      <h3 className={styles.synergyName}>Faction tiers</h3>
      {preview.factions.length === 0 ? (
        <p className={page.caption}>Draft fighters to build faction tiers.</p>
      ) : (
        <ul className={styles.synergyList} aria-label="Faction tiers">
          {preview.factions.map((f) => (
            <li key={f.faction} className={styles.synergy} data-faction={f.faction}>
              <FactionEmblem faction={f.faction} size={30} />
              <span className={styles.synergyText}>
                <span className={styles.synergyName}>
                  {f.faction} · {f.count} drafted
                  {f.activeTier != null ? ` · tier ${f.activeTier} active` : ''}
                  {f.nextTierAt != null ? ` · next tier at ${f.nextTierAt.toString()}` : ''}
                </span>
                {f.activeSynergy != null && <Rule synergy={f.activeSynergy} />}
              </span>
            </li>
          ))}
        </ul>
      )}

      {preview.partnerships.length > 0 && (
        <>
          <h3 className={styles.synergyName}>Cross-faction partnerships</h3>
          <ul className={styles.synergyList} aria-label="Partnerships">
            {preview.partnerships.map((p) => (
              <li
                key={p.synergy.id}
                className={styles.synergy}
                data-active={p.active ? 'true' : undefined}
              >
                <span className={styles.synergyText}>
                  <span className={styles.synergyName}>
                    {p.synergy.factions
                      .map((faction, i) => `${faction} ${(p.counts[i] ?? 0).toString()}/2`)
                      .join(' + ')}
                    {p.synergy.beneficiary != null
                      ? ` · for your ${p.synergy.beneficiary} fighter`
                      : ''}
                    {p.active ? ' · eligible' : ' · not yet'}
                  </span>
                  <Rule synergy={p.synergy} />
                </span>
              </li>
            ))}
          </ul>
        </>
      )}

      <h3 className={styles.synergyName}>Battle order</h3>
      <p className={page.caption}>
        {preview.previousFactions.length === 0
          ? 'No duel fought yet this set.'
          : `Your fighters so far this set: ${preview.previousFactions.join(' → ')}.`}
      </p>
      {preview.battleOrder.length > 0 && (
        <ul className={styles.synergyList} aria-label="Reachable pairs and chains">
          {preview.battleOrder.map((o) => (
            <li
              key={o.synergy.id}
              className={styles.synergy}
              data-active={o.matched > 0 ? 'true' : undefined}
            >
              <span className={styles.synergyText}>
                <span className={styles.synergyName}>
                  {o.synergy.factions.join(' → ')}
                  {o.matched > 0
                    ? ` · ${o.matched.toString()} of ${o.synergy.factions.length.toString()} played`
                    : ''}
                  {o.replacesPair != null ? ` · replaces ${o.replacesPair.name}` : ''}
                </span>
                <Rule synergy={o.synergy} />
              </span>
            </li>
          ))}
        </ul>
      )}

      {preview.nextDuel.length > 0 && (
        <>
          <h3 className={styles.synergyName}>If you play next</h3>
          <ul className={styles.synergyList} aria-label="Synergies for your next fighter">
            {preview.nextDuel.map((f) => {
              const parts = [f.tier, f.partnership, f.battleOrder].filter(
                (s): s is SynergyInfo => s != null,
              );
              return (
                <li key={f.characterId} className={styles.synergy}>
                  <span className={styles.synergyText}>
                    <span className={styles.synergyName}>{name(f.characterId)}</span>
                    <span className={page.caption}>
                      {parts.length === 0
                        ? 'No synergy selected.'
                        : parts.map((s) => s.name).join(' · ')}
                      {f.replacedPair != null ? ` (replaces ${f.replacedPair.name})` : ''}
                    </span>
                  </span>
                </li>
              );
            })}
          </ul>
          <p className={page.caption}>
            Conditions on each synergy are checked in the duel itself; events and opposing effects
            may still suppress or change them.
          </p>
        </>
      )}
    </section>
  );
}
