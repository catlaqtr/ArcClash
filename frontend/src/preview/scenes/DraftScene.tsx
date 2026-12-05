import { LayoutGroup } from 'motion/react';
import { useState } from 'react';

import { PlaqueButton } from '../../components/Plaque';
import { DraftHeader } from '../../draft/DraftHeader';
import { DraftOffer } from '../../draft/DraftOffer';
import { RosterSynergies } from '../../draft/RosterSynergies';
import { RosterTray } from '../../draft/RosterTray';
import styles from '../../draft/Draft.module.css';
import scene from '../../screens/page.module.css';
import { character, DRAFT_DEMO, DRAFT_SYNERGIES } from '../demoData';

/** The draft table on demonstration data; a real match uses the same parts with the server's view. */
export function DraftScene() {
  const [selected, setSelected] = useState<string | null>(null);
  const [confirmed, setConfirmed] = useState<string | null>(null);
  const roster = confirmed === null ? DRAFT_DEMO.roster : [...DRAFT_DEMO.roster, confirmed];
  const pickNumber = DRAFT_DEMO.roster.length + 1;
  const selectedCard = selected === null ? null : character(selected);

  const reset = () => {
    setSelected(null);
    setConfirmed(null);
  };

  return (
    <div className={`${scene.scene} ${styles.draft}`}>
      <DraftHeader setNumber={1} pickNumber={pickNumber} picked={roster.length} />

      <LayoutGroup>
        <DraftOffer
          offer={DRAFT_DEMO.offer.map(character)}
          selected={selected}
          onSelect={setSelected}
          replacement={
            confirmed === null ? undefined : (
              <>
                <p className={styles.waitingTitle}>Pick confirmed</p>
                <p className={scene.caption}>
                  In a match the server now deals pick {pickNumber + 1}: three cards never offered
                  before in this set.
                </p>
                <PlaqueButton onClick={reset}>Reset demo</PlaqueButton>
              </>
            )
          }
          status={
            confirmed !== null
              ? `${character(confirmed).name} joins your team.`
              : selectedCard === null
                ? 'Select a card to draft.'
                : `${selectedCard.name} · ${selectedCard.factions.join(' · ')}`
          }
          confirmLabel="Confirm pick"
          confirmDisabled={selected === null || confirmed !== null}
          onConfirm={() => {
            setConfirmed(selected);
          }}
        />

        <div className={styles.lower}>
          <RosterTray roster={roster.map(character)} />
          <RosterSynergies
            synergies={DRAFT_SYNERGIES.roster}
            footnote={
              <p className={scene.demoNote}>
                Demonstration: synergy progress as the server reports it
              </p>
            }
          />
        </div>
      </LayoutGroup>
    </div>
  );
}
