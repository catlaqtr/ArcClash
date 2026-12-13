import { useEffect, useId } from 'react';
import { Link } from 'react-router';

import type { DevelopmentPack } from '../../api/practiceSchemas';
import { deckProblemSummary } from '../../decks/findings';
import { useDeckValidation, useDecks } from '../../decks/hooks';
import { READY_MADE, type DeckChoiceState } from './deckChoiceState';
import styles from './Menu.module.css';

/**
 * E6: which deck the player brings to a development match. Drafts are listed but cannot be
 * chosen; a complete deck is usable once the server's validation accepts it. The CPU plays the
 * pack's ready-made deck, or (E7, `cpuDecks`) the CPU deck chosen below, and never sees this one.
 */
export function DeckChoice({
  pack,
  value,
  onChange,
  onState,
  cpuDecks = false,
}: {
  pack: DevelopmentPack;
  value: string;
  onChange: (deckId: string) => void;
  onState: (state: DeckChoiceState) => void;
  cpuDecks?: boolean;
}) {
  const cpuDeckText = cpuDecks ? 'the CPU deck chosen below' : 'the ready-made deck';
  const id = useId();
  const decks = useDecks().filter((d) => d.rulesetVersion === pack.rulesetVersion);
  const characters = pack.deck.characterIds.length;
  const magic = pack.deck.magicIds.length;
  const complete = (d: { characterIds: readonly string[]; magicIds: readonly string[] }) =>
    d.characterIds.length === characters && d.magicIds.length === magic;
  const chosen = value === READY_MADE ? null : (decks.find((d) => d.id === value) ?? null);
  const validation = useDeckValidation(chosen !== null && complete(chosen) ? chosen : null);

  const state: DeckChoiceState =
    chosen === null
      ? { kind: 'ready-made' }
      : validation.data?.valid === true
        ? { kind: 'custom', deck: { characterIds: chosen.characterIds, magicIds: chosen.magicIds } }
        : { kind: 'blocked' };
  const stateKey = JSON.stringify(state);
  useEffect(() => {
    onState(state);
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [stateKey]);

  // A deleted deck falls back to the ready-made one.
  useEffect(() => {
    if (value !== READY_MADE && chosen === null) {
      onChange(READY_MADE);
    }
  }, [value, chosen, onChange]);

  return (
    <div className={styles.developmentField}>
      <label htmlFor={`${id}-deck`}>Your deck</label>
      <select
        id={`${id}-deck`}
        value={chosen === null ? READY_MADE : chosen.id}
        aria-describedby={`${id}-status`}
        onChange={(e) => {
          onChange(e.target.value);
        }}
      >
        <option value={READY_MADE}>Ready-made deck</option>
        {decks.map((d) => (
          <option key={d.id} value={d.id} disabled={!complete(d)}>
            {d.name}
            {complete(d) ? '' : ' (draft)'}
          </option>
        ))}
      </select>
      <p id={`${id}-status`} className={styles.developmentNote} role="status">
        {chosen === null
          ? `The CPU plays ${cpuDeckText} either way.`
          : !complete(chosen)
            ? `${chosen.name} is a draft: finish it before playing.`
            : validation.isPending
              ? 'Checking the deck…'
              : validation.isError
                ? 'The deck could not be checked. Try again in a moment.'
                : validation.data.valid
                  ? `${chosen.name} is ready. The CPU plays ${cpuDeckText} and never sees yours.`
                  : `${chosen.name} cannot be used: ${deckProblemSummary(validation.data.errors[0]?.code ?? '')}. Open it in the deck builder to fix it.`}{' '}
        <Link to={chosen === null ? '/decks' : `/decks/${chosen.id}`}>
          {chosen === null ? 'Build a deck' : 'Edit deck'}
        </Link>
      </p>
    </div>
  );
}
