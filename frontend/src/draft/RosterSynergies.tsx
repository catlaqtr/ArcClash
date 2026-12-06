import type { ReactNode } from 'react';

import type { YourSynergies } from '../api/schemas';
import { FactionEmblem } from '../art/FactionEmblem';
import { effectsText } from '../components/effectText';
import page from '../screens/page.module.css';
import styles from './Draft.module.css';

/**
 * Roster synergy progress exactly as the server reports it (`yourSynergies.roster`): how many
 * fighters of each faction are drafted, the tier that is active and the next one. The client
 * never works out a synergy itself.
 */
export function RosterSynergies({
  synergies,
  footnote,
}: {
  synergies: YourSynergies['roster'];
  footnote?: ReactNode;
}) {
  return (
    <section className={styles.synergies} aria-labelledby="synergy-title">
      <h2 id="synergy-title" className={styles.panelTitle}>
        Roster synergies
      </h2>
      {synergies.length === 0 ? (
        <p className={page.caption}>This match&apos;s ruleset has no roster synergies.</p>
      ) : (
        <ul className={styles.synergyList}>
          {synergies.map((entry) => {
            const active = entry.activeTier;
            const next = entry.nextTier;
            const goal = next ?? active;
            return (
              <li key={entry.id} className={styles.synergy} data-faction={entry.faction}>
                <FactionEmblem faction={entry.faction} size={34} />
                <span className={styles.synergyText}>
                  <span className={styles.synergyName}>
                    {entry.faction} · {entry.count} drafted
                  </span>
                  {active !== null && (
                    <span className={page.caption}>
                      <strong>{active.name}</strong> active: {effectsText(active.effects)}
                    </span>
                  )}
                  {next !== null && (
                    <span className={page.caption}>
                      {next.name} at {next.minimumCount}: {effectsText(next.effects)}
                    </span>
                  )}
                </span>
                {goal !== null && (
                  <span className={styles.meter} aria-hidden="true">
                    {Array.from({ length: goal.minimumCount }, (_, i) => (
                      <span key={i} data-on={i < entry.count ? 'true' : undefined} />
                    ))}
                  </span>
                )}
              </li>
            );
          })}
        </ul>
      )}
      {footnote}
    </section>
  );
}
