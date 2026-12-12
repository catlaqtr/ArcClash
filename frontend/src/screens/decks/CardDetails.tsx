import { useEffect, useId, useRef } from 'react';

import type { Collection, DeckIds } from '../../api/deckSchemas';
import { CharacterCard } from '../../components/CharacterCard';
import { MagicCard } from '../../components/MagicCard';
import { hasCard, hasRoom } from '../../decks/deckModel';
import { categoryLabel } from '../../decks/filters';
import { magicTone, toCard, type CardRef } from './deckUi';
import styles from './Decks.module.css';

/**
 * Everything about one card: printed stats, the server's generated rules text, its categories
 * and, for magic, who may use it. A modal dialog: focus moves in, Escape closes it and focus
 * returns to the button that opened it.
 */
export function CardDetails({
  collection,
  card,
  deck,
  onAdd,
  onRemove,
  onClose,
}: {
  collection: Collection;
  card: CardRef;
  deck: DeckIds | null;
  onAdd?: (card: CardRef) => void;
  onRemove?: (card: CardRef) => void;
  onClose: () => void;
}) {
  const titleId = useId();
  const dialog = useRef<HTMLDivElement>(null);
  const closeButton = useRef<HTMLButtonElement>(null);

  useEffect(() => {
    const opener = document.activeElement instanceof HTMLElement ? document.activeElement : null;
    closeButton.current?.focus();
    return () => {
      opener?.focus();
    };
  }, []);

  const character =
    card.kind === 'character' ? collection.characters.find((c) => c.id === card.id) : undefined;
  const magic = card.kind === 'magic' ? collection.magic.find((m) => m.id === card.id) : undefined;
  const name = character?.name ?? magic?.name ?? card.id;
  const inDeck = deck !== null && hasCard(deck, card.kind, card.id);
  const room = deck !== null && hasRoom(deck, card.kind, collection.deckRules);
  const factionInDeck =
    magic?.faction == null || deck === null
      ? null
      : deck.characterIds.filter(
          (id) => collection.characters.find((c) => c.id === id)?.faction === magic.faction,
        ).length;

  return (
    <div
      className={styles.backdrop}
      onClick={onClose}
      onKeyDown={(e) => {
        if (e.key === 'Escape') {
          e.stopPropagation();
          onClose();
        }
        if (e.key === 'Tab' && dialog.current !== null) {
          const focusable = dialog.current.querySelectorAll<HTMLElement>(
            'button:not([disabled]), [href], input, select, textarea',
          );
          const first = focusable[0];
          const last = focusable[focusable.length - 1];
          if (e.shiftKey && document.activeElement === first) {
            e.preventDefault();
            last?.focus();
          } else if (!e.shiftKey && document.activeElement === last) {
            e.preventDefault();
            first?.focus();
          }
        }
      }}
    >
      <div
        ref={dialog}
        className={styles.dialog}
        role="dialog"
        aria-modal="true"
        aria-labelledby={titleId}
        onClick={(e) => {
          e.stopPropagation();
        }}
      >
        <header className={styles.dialogHeader}>
          <h2 id={titleId} className={styles.dialogTitle}>
            {name}
          </h2>
          <button ref={closeButton} type="button" className={styles.smallButton} onClick={onClose}>
            Close
          </button>
        </header>
        <div className={styles.dialogBody}>
          {character !== undefined && (
            <>
              <CharacterCard
                card={toCard(character)}
                size="md"
                state={inDeck ? 'selected' : 'idle'}
              />
              <dl className={styles.facts}>
                <dt>Faction</dt>
                <dd>{character.faction}</dd>
                <dt>Stats</dt>
                <dd>
                  ATK {character.attack} · DEF {character.defense} · SPD {character.speed} · total{' '}
                  {character.total}
                </dd>
                <dt>Ability strength</dt>
                <dd>{categoryLabel(character.strength)}</dd>
                <dt>Ability</dt>
                <dd>
                  {character.ability == null ? (
                    'None'
                  ) : (
                    <>
                      <strong>{character.ability.name}.</strong> {character.ability.rulesText}
                    </>
                  )}
                </dd>
                {character.abilityCategories.length > 0 && (
                  <>
                    <dt>Ability categories</dt>
                    <dd>{character.abilityCategories.map(categoryLabel).join(', ')}</dd>
                  </>
                )}
                {character.effectKinds.length > 0 && (
                  <>
                    <dt>Effects</dt>
                    <dd>{character.effectKinds.map(categoryLabel).join(', ')}</dd>
                  </>
                )}
              </dl>
            </>
          )}
          {magic !== undefined && (
            <>
              <MagicCard
                card={magic}
                tone={magicTone(magic)}
                size="md"
                state={inDeck ? 'selected' : 'idle'}
              />
              <dl className={styles.facts}>
                <dt>Who may use it</dt>
                <dd>
                  {magic.faction == null
                    ? 'Universal: any fighter may use it.'
                    : `Faction magic: only ${magic.faction} fighters may use it.`}
                  {factionInDeck !== null &&
                    ` This deck has ${String(factionInDeck)} ${magic.faction ?? ''} character${factionInDeck === 1 ? '' : 's'}.`}
                </dd>
                <dt>Rules</dt>
                <dd>{magic.description}</dd>
                {magic.category != null && (
                  <>
                    <dt>Category</dt>
                    <dd>{categoryLabel(magic.category)}</dd>
                  </>
                )}
                {magic.effectKinds.length > 0 && (
                  <>
                    <dt>Effects</dt>
                    <dd>{magic.effectKinds.map(categoryLabel).join(', ')}</dd>
                  </>
                )}
                {magic.unsuppressible && (
                  <>
                    <dt>Suppression</dt>
                    <dd>Cannot be suppressed.</dd>
                  </>
                )}
              </dl>
            </>
          )}
          {character === undefined && magic === undefined && (
            <p>This card is not part of {collection.label}.</p>
          )}
        </div>
        {deck !== null && (character !== undefined || magic !== undefined) && (
          <footer className={styles.dialogFooter}>
            <p className={styles.caption}>
              {inDeck
                ? 'In this deck.'
                : room
                  ? 'Not in this deck.'
                  : 'The deck is full for this card type.'}
            </p>
            {inDeck ? (
              <button
                type="button"
                className={styles.smallButton}
                data-variant="remove"
                onClick={() => onRemove?.(card)}
              >
                Remove from deck
              </button>
            ) : (
              <button
                type="button"
                className={styles.smallButton}
                data-variant="add"
                disabled={!room}
                onClick={() => onAdd?.(card)}
              >
                Add to deck
              </button>
            )}
          </footer>
        )}
      </div>
    </div>
  );
}
