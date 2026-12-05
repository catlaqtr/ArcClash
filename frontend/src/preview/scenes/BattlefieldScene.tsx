import { useEffect, useState } from 'react';

import { Battlefield, type DuelChoice } from '../../board/Battlefield';
import styles from '../../board/Board.module.css';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import {
  BATTLEFIELD_DEMO as DEMO,
  BATTLEFIELD_SYNERGIES as SYNERGIES,
  character,
  CONTENT,
  event,
  magic,
  magicLook,
} from '../demoData';
import scene from '../../screens/page.module.css';

const OPPONENT_HIDDEN_FIGHTERS = 3;

/** The board with hand-written state: lock-in only pretends the opponent commits. */
export function BattlefieldScene() {
  const [choice, setChoice] = useState<DuelChoice>({
    fighter: 'ninja_mist_runner',
    stance: 'SPEED',
    magic: null,
  });
  const [locked, setLocked] = useState(false);
  const [opponentReady, setOpponentReady] = useState(false);

  useEffect(() => {
    if (!locked) {
      return;
    }
    const timer = setTimeout(() => {
      setOpponentReady(true);
    }, 1400);
    return () => {
      clearTimeout(timer);
    };
  }, [locked]);

  const reset = () => {
    setLocked(false);
    setOpponentReady(false);
  };

  return (
    <Battlefield
      setNumber={1}
      duelNumber={3}
      yourWins={1}
      opponentWins={1}
      priority="you"
      event={event(DEMO.event)}
      opponent={{
        name: 'CPU',
        ready: opponentReady,
        fightersRemaining: OPPONENT_HIDDEN_FIGHTERS,
        revealedFighters: DEMO.opponentRevealed.map(character),
        revealedMagic: DEMO.opponentRevealedMagic.map(magic),
        unrevealedMagic: 1,
      }}
      roster={DEMO.roster.map(({ id, played }) => ({ card: character(id), played }))}
      synergies={SYNERGIES}
      magic={DEMO.magic.map(({ id, used }) => ({ card: magic(id), used }))}
      magicLook={magicLook}
      counterBonus={CONTENT.counterBonus}
      choice={choice}
      onChoice={setChoice}
      locked={locked}
      actions={
        !locked ? (
          <PlaqueButton
            variant="primary"
            size="lg"
            disabled={choice.fighter === null || choice.stance === null}
            onClick={() => {
              setLocked(true);
            }}
          >
            Lock in
          </PlaqueButton>
        ) : (
          <div className={styles.lockedActions}>
            {opponentReady ? (
              <PlaqueLink to="/preview/duel" variant="primary" size="lg">
                Reveal
              </PlaqueLink>
            ) : (
              <p className={styles.waitingText}>Waiting for the opponent…</p>
            )}
            <PlaqueButton onClick={reset}>Reset demo</PlaqueButton>
          </div>
        )
      }
      footer={
        <p className={scene.demoNote}>
          Demonstration board: hand-written state in the server&apos;s view shape. In a match,
          lock-in sends a command and the server resolves the duel.
        </p>
      }
    />
  );
}
