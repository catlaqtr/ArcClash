import { LayoutGroup } from 'motion/react';
import { useState } from 'react';

import type { MatchView } from '../../api/schemas';
import { Notice } from '../../components/Notice';
import { DraftHeader } from '../../draft/DraftHeader';
import { DraftOffer } from '../../draft/DraftOffer';
import { RosterSynergies } from '../../draft/RosterSynergies';
import { SynergyPreviewPanel } from '../../draft/SynergyPreviewPanel';
import { RosterTray } from '../../draft/RosterTray';
import styles from '../../draft/Draft.module.css';
import { setScore } from '../../match/championship';
import { useMatchCommand } from '../../match/useMatchCommand';
import page from '../page.module.css';

/**
 * `awaiting: YOUR_DRAFT_PICK`: the server's current offer of three cards. Confirming sends the
 * pick for this exact position; the next offer (or magic selection) arrives in the new view.
 */
export function DraftScreen({ view }: { view: MatchView }) {
  const command = useMatchCommand(view.matchId);
  const draft = view.draft;
  const pickNumber = draft?.pickNumber ?? view.roster.length + 1;
  const offer = draft?.currentOffer ?? [];
  // A selection belongs to one pick: a new offer starts with nothing selected.
  const [choice, setChoice] = useState<{ pick: number; id: string | null }>({
    pick: pickNumber,
    id: null,
  });
  const selected = choice.pick === pickNumber ? choice.id : null;
  const selectedCard = offer.find((card) => card.id === selected) ?? null;

  const confirm = () => {
    if (draft === null || selectedCard === null) {
      return;
    }
    void command.send({
      action: 'draft-picks',
      body: {
        setNumber: view.setNumber,
        pickNumber: draft.pickNumber,
        characterId: selectedCard.id,
      },
    });
  };

  return (
    <div className={`${page.scene} ${styles.draft}`}>
      <DraftHeader
        setNumber={view.setNumber}
        pickNumber={pickNumber}
        picked={view.roster.length}
        sets={setScore(view)}
        opponentName={view.opponent.kind === 'CPU' ? 'CPU' : 'Opponent'}
      />
      {command.message !== null && (
        <Notice tone={command.message.tone} onDismiss={command.clearMessage}>
          {command.message.text}
        </Notice>
      )}

      <LayoutGroup>
        <DraftOffer
          offer={offer}
          selected={selected}
          onSelect={(id) => {
            setChoice({ pick: pickNumber, id });
          }}
          locked={command.busy}
          status={
            selectedCard === null
              ? 'Select a card to draft.'
              : command.busy
                ? `Drafting ${selectedCard.name}…`
                : `${selectedCard.name} · ${selectedCard.factions.join(' · ')}`
          }
          confirmLabel={command.busy ? 'Drafting…' : 'Confirm pick'}
          confirmDisabled={selectedCard === null || command.busy}
          confirmBusy={command.busy}
          onConfirm={confirm}
        />

        <div className={styles.lower}>
          <RosterTray roster={view.roster.map((entry) => entry.character)} />
          {view.contract === 'V3' ? (
            <SynergyPreviewPanel
              preview={view.synergyPreview}
              fighterName={(id) =>
                view.roster.find((r) => r.character.id === id)?.character.name ?? id
              }
            />
          ) : (
            <RosterSynergies synergies={view.yourSynergies?.roster ?? []} />
          )}
        </div>
      </LayoutGroup>
    </div>
  );
}
