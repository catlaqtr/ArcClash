import { useState } from 'react';

import type { MatchView } from '../../api/schemas';
import { useMagicLook } from '../../app/useMagicLook';
import { PlaqueButton } from '../../components/Plaque';
import { StatusPanel } from '../../components/StatusPanel';
import { DuelStage } from '../../duel/DuelStage';
import type { PendingDuel } from '../../duel/presentationQueue';
import page from '../page.module.css';
import styles from './Reveal.module.css';

/** What Continue leads to, named only once the duel has been shown. */
function continueLabel(view: MatchView, behind: number, setNumber: number): string {
  if (behind > 0) {
    return 'Next resolved duel';
  }
  if (view.status === 'MATCH_COMPLETE') {
    return 'See the match result';
  }
  // E8: the duel decided its set and the next set has started.
  if (view.mode === 'CHAMPIONSHIP' && setNumber < view.setNumber) {
    return 'See the set result';
  }
  switch (view.awaiting) {
    case 'YOUR_EVENT_CHOICE':
      return 'Choose the next event';
    case 'YOUR_DUEL_SUBMISSION':
      return view.duelNumber === null ? 'Continue' : `On to duel ${view.duelNumber.toString()}`;
    case 'YOUR_DRAFT_PICK':
      return 'Draft the next set';
    default:
      return 'Continue';
  }
}

/** How a resolved duel is shown: played from the start, or opened on its result. */
export type RevealMode = 'watch' | 'result';

/**
 * A newly resolved duel, presented before the state that follows it (the next event, the result).
 * Played automatically after the player's own lock-in; a duel that was already resolved when the
 * page opened (reload, another tab) asks first, unless `resumeMode` carries the answer the player
 * gave for an earlier one: watch it, or see the result directly.
 */
export function RevealScreen({
  view,
  pending,
  resumeMode,
  onDone,
}: {
  view: MatchView;
  pending: PendingDuel;
  resumeMode: RevealMode | null;
  onDone: (mode: RevealMode) => void;
}) {
  const look = useMagicLook();
  const [mode, setMode] = useState<'ask' | RevealMode>(
    pending.resumed ? (resumeMode ?? 'ask') : 'watch',
  );
  const { duel } = pending;
  const opponentName = view.opponent.kind === 'CPU' ? 'CPU' : 'Opponent';

  if (mode === 'ask') {
    return (
      <StatusPanel
        tone="info"
        title={`Duel ${duel.duelNumber.toString()} has been resolved`}
        actions={
          <>
            <PlaqueButton
              variant="primary"
              onClick={() => {
                setMode('watch');
              }}
            >
              Watch the duel
            </PlaqueButton>
            <PlaqueButton
              onClick={() => {
                setMode('result');
              }}
            >
              Show the result
            </PlaqueButton>
          </>
        }
      >
        <p>
          The server resolved it before this page opened (after a reload, or in another tab). Its
          outcome is stored; watch the reveal or go straight to the result.
        </p>
      </StatusPanel>
    );
  }

  return (
    <div className={`${page.scene} ${styles.reveal}`}>
      <header className={page.header}>
        <p className={page.eyebrow}>
          Set {duel.setNumber} · Duel {duel.duelNumber}
        </p>
        <h1 className={styles.title}>Reveal</h1>
      </header>
      <DuelStage
        duel={duel}
        you={view.you}
        opponentLabel={opponentName}
        magicLook={look}
        startAtEnd={mode === 'result'}
        whenFinished={
          <PlaqueButton
            variant="primary"
            onClick={() => {
              onDone(mode);
            }}
          >
            {continueLabel(view, pending.behind, duel.setNumber)}
          </PlaqueButton>
        }
      />
    </div>
  );
}
