import { motion } from 'motion/react';
import { useState } from 'react';

import type { MatchView } from '../../api/schemas';
import { useMagicLook } from '../../app/useMagicLook';
import { EyeOffIcon } from '../../art/Icons';
import { MagicCard } from '../../components/MagicCard';
import { Notice } from '../../components/Notice';
import { PlaqueButton } from '../../components/Plaque';
import { MAGIC_PICKS } from '../../draft/constants';
import draft from '../../draft/Draft.module.css';
import { RosterSynergies } from '../../draft/RosterSynergies';
import { SynergyPreviewPanel } from '../../draft/SynergyPreviewPanel';
import { RosterTray } from '../../draft/RosterTray';
import { SetScore } from '../../components/SetScore';
import { setScore } from '../../match/championship';
import { useMatchCommand } from '../../match/useMatchCommand';
import page from '../page.module.css';
import styles from './MagicSelection.module.css';

/**
 * `awaiting: YOUR_MAGIC_SELECTION`: choose exactly two of the eight magic cards for this set.
 * Selecting a third is not possible; deselect one to change the choice.
 */
export function MagicSelectionScreen({ view }: { view: MatchView }) {
  const sets = setScore(view);
  const command = useMatchCommand(view.matchId);
  const look = useMagicLook();
  const [picked, setPicked] = useState<readonly string[]>([]);
  const deck = view.magic.deck;
  const full = picked.length >= MAGIC_PICKS;
  const name = (id: string) => deck.find((card) => card.id === id)?.name ?? id;

  const toggle = (id: string) => {
    setPicked((current) =>
      current.includes(id)
        ? current.filter((other) => other !== id)
        : current.length >= MAGIC_PICKS
          ? current
          : [...current, id],
    );
  };

  const confirm = () => {
    const [first, second] = picked;
    if (first === undefined || second === undefined) {
      return;
    }
    void command.send({
      action: 'magic-selection',
      body: { setNumber: view.setNumber, magicIds: [first, second] },
    });
  };

  const status =
    picked.length === 0
      ? `Choose ${MAGIC_PICKS} magic cards.`
      : picked.length < MAGIC_PICKS
        ? `${picked.map(name).join(' · ')} · choose one more.`
        : command.busy
          ? 'Sealing your magic…'
          : picked.map(name).join(' · ');

  return (
    <div className={`${page.scene} ${draft.draft}`}>
      <header className={draft.head}>
        <div className={page.header}>
          <p className={page.eyebrow}>Set {view.setNumber} · Magic</p>
          {sets !== null && (
            <SetScore
              score={sets}
              opponentName={view.opponent.kind === 'CPU' ? 'CPU' : 'Opponent'}
            />
          )}
          <h1 className={page.title}>
            Choose {MAGIC_PICKS} magic cards{' '}
            <span className={draft.of}>
              {picked.length} / {MAGIC_PICKS}
            </span>
          </h1>
          <p className={page.lede}>
            Two of your eight magic cards go into this set. Each can be used once, at most one per
            duel. Your opponent sees a card only when you use it.
            {view.setNumber > 1 && ' Every set you choose again from all eight.'}
          </p>
        </div>
      </header>
      {command.message !== null && (
        <Notice tone={command.message.tone} onDismiss={command.clearMessage}>
          {command.message.text}
        </Notice>
      )}

      <section className={draft.table} aria-labelledby="deck-title">
        <h2 id="deck-title" className="visually-hidden">
          Your magic deck
        </h2>
        <ul className={styles.grid}>
          {deck.map((card, index) => {
            const chosen = picked.includes(card.id);
            return (
              <motion.li
                key={card.id}
                initial={{ opacity: 0, y: 24 }}
                animate={{ opacity: 1, y: 0 }}
                transition={{ delay: 0.05 * index, duration: 0.35, ease: [0.2, 0.8, 0.2, 1] }}
              >
                <MagicCard
                  card={card}
                  {...look(card.id)}
                  size="md"
                  state={chosen ? 'selected' : full || command.busy ? 'disabled' : 'idle'}
                  onSelect={
                    command.busy
                      ? undefined
                      : () => {
                          toggle(card.id);
                        }
                  }
                />
              </motion.li>
            );
          })}
        </ul>
        {full && !command.busy && (
          <p className={page.caption}>Deselect a card to choose a different one.</p>
        )}
        <div className={draft.confirmBar}>
          <p className={draft.selection} aria-live="polite">
            {status}
          </p>
          <PlaqueButton
            variant="primary"
            size="lg"
            disabled={picked.length !== MAGIC_PICKS || command.busy}
            aria-busy={command.busy || undefined}
            onClick={confirm}
          >
            {command.busy ? 'Confirming…' : 'Confirm magic'}
          </PlaqueButton>
        </div>
        <p className={draft.private}>
          <EyeOffIcon /> Your magic stays hidden until you use it.
        </p>
      </section>

      <div className={draft.lower}>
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
    </div>
  );
}
