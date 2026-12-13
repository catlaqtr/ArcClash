import { motion } from 'motion/react';
import { useState } from 'react';

import type { MatchView } from '../../api/schemas';
import { CharacterCard } from '../../components/CharacterCard';
import { EventCard } from '../../components/EventCard';
import { Notice } from '../../components/Notice';
import { PlaqueButton } from '../../components/Plaque';
import { ScoreBoard } from '../../components/ScoreBoard';
import { setScore } from '../../match/championship';
import { nextDuelNumber } from '../../match/phase';
import { useMatchCommand } from '../../match/useMatchCommand';
import page from '../page.module.css';
import styles from './EventChoice.module.css';

/**
 * `awaiting: YOUR_EVENT_CHOICE`: the previous duel's loser chooses the next duel's event from two
 * the server offered at random. The choice is then shown to both sides before anyone commits.
 */
export function EventChoiceScreen({ view }: { view: MatchView }) {
  const command = useMatchCommand(view.matchId);
  const [selected, setSelected] = useState<string | null>(null);
  const duelNumber = nextDuelNumber(view);
  const options = view.eventChoice;
  const chosen = options.find((event) => event.id === selected) ?? null;
  const opponentName = view.opponent.kind === 'CPU' ? 'CPU' : 'Opponent';

  const confirm = () => {
    if (chosen === null) {
      return;
    }
    void command.send({
      action: 'event-choice',
      body: { setNumber: view.setNumber, duelNumber, eventId: chosen.id },
    });
  };

  return (
    <div className={`${page.scene} ${styles.choice}`}>
      <header className={styles.head}>
        <div className={page.header}>
          <p className={page.eyebrow}>
            Set {view.setNumber} · Duel {duelNumber}
          </p>
          <h1 className={page.title}>Choose the battlefield</h1>
          <p className={page.lede}>
            You lost duel {duelNumber - 1}, so you choose the event for duel {duelNumber} from two
            drawn at random. It is announced to both sides before fighters are chosen.
          </p>
        </div>
        <div className={styles.scoreBox}>
          <ScoreBoard
            setNumber={view.setNumber}
            duelNumber={duelNumber}
            yourWins={view.score.yourDuelWins}
            opponentWins={view.score.opponentDuelWins}
            priority={
              view.priorityHolder === null
                ? null
                : view.priorityHolder === view.you
                  ? 'you'
                  : 'opponent'
            }
            opponentName={opponentName}
            sets={setScore(view)}
          />
        </div>
      </header>

      {command.message !== null && (
        <Notice tone={command.message.tone} onDismiss={command.clearMessage}>
          {command.message.text}
        </Notice>
      )}

      <section className={styles.options} aria-labelledby="options-title">
        <h2 id="options-title" className="visually-hidden">
          Offered events
        </h2>
        <ul className={styles.list}>
          {options.map((event, index) => (
            <motion.li
              key={event.id}
              initial={{ opacity: 0, y: 24 }}
              animate={{ opacity: 1, y: 0 }}
              transition={{ delay: 0.12 * index, duration: 0.4, ease: [0.2, 0.8, 0.2, 1] }}
            >
              <EventCard
                event={event}
                size="lg"
                selected={selected === event.id}
                onSelect={
                  command.busy
                    ? undefined
                    : () => {
                        setSelected(event.id);
                      }
                }
              />
            </motion.li>
          ))}
        </ul>
        <div className={styles.confirmBar}>
          <p className={styles.selection} aria-live="polite">
            {chosen === null ? 'Choose one event.' : chosen.name}
          </p>
          <PlaqueButton
            variant="primary"
            size="lg"
            disabled={chosen === null || command.busy}
            aria-busy={command.busy || undefined}
            onClick={confirm}
          >
            {command.busy ? 'Announcing…' : 'Choose event'}
          </PlaqueButton>
        </div>
      </section>

      <section className={styles.team} aria-labelledby="team-title">
        <h2 id="team-title" className={styles.panelTitle}>
          Your team
        </h2>
        <ul className={styles.roster}>
          {view.roster.map(({ character, played }) => (
            <li key={character.id}>
              <CharacterCard card={character} size="sm" state={played ? 'consumed' : 'idle'} />
            </li>
          ))}
        </ul>
        {view.opponent.revealedFighters.length > 0 && (
          <>
            <h2 className={styles.panelTitle}>{opponentName} fighters already fought</h2>
            <ul className={styles.roster}>
              {view.opponent.revealedFighters.map((card) => (
                <li key={card.id}>
                  <CharacterCard card={card} size="sm" state="consumed" />
                </li>
              ))}
            </ul>
          </>
        )}
      </section>
    </div>
  );
}
