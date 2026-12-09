import type { ReactNode } from 'react';

import type { Card, Stat, Stats } from '../api/schemas';
import { factionStyle, primaryFaction } from '../art/factions';
import { FactionEmblem } from '../art/FactionEmblem';
import { CheckIcon, StanceIcon } from '../art/Icons';
import { Portrait } from '../art/Portrait';
import styles from './CharacterCard.module.css';
import { STAT_LABEL, STAT_ORDER, STAT_SHORT, initials, statValue } from './stats';

export type CardSize = 'sm' | 'md' | 'lg';
export type CharacterCardState = 'idle' | 'selected' | 'consumed' | 'disabled';

export interface CharacterCardProps {
  readonly card: Card;
  readonly size?: CardSize;
  readonly state?: CharacterCardState;
  /** Makes the card a button (offered draft card, selectable fighter). */
  readonly onSelect?: () => void;
  /** Stats to show instead of the printed ones (duel values from the server). */
  readonly stats?: Stats;
  readonly changes?: Partial<Record<Stat, 'up' | 'down'>>;
  /** The final-stance stat that counts twice in Duel Power. */
  readonly doubled?: Stat | null;
  readonly className?: string;
  readonly children?: ReactNode;
}

const STATE_TEXT: Record<CharacterCardState, string> = {
  idle: '',
  selected: 'Selected.',
  consumed: 'Already fought this set.',
  disabled: 'Unavailable.',
};

/** A character card: portrait, name, faction and the three stats, in one of four states. */
export function CharacterCard({
  card,
  size = 'md',
  state = 'idle',
  onSelect,
  stats,
  changes,
  doubled = null,
  className,
  children,
}: CharacterCardProps) {
  const faction = primaryFaction(card.factions);
  const style = factionStyle(faction);
  const shown: Stats = stats ?? { attack: card.attack, defense: card.defense, speed: card.speed };
  const interactive = onSelect !== undefined && state !== 'consumed' && state !== 'disabled';
  const classes = [
    styles.card,
    styles[size],
    styles[state],
    interactive ? styles.interactive : '',
    className ?? '',
  ].join(' ');

  const body = (
    <>
      <span className={styles.frame} aria-hidden="true" />
      <span className={styles.inner}>
        <span className={styles.art}>
          <Portrait
            seed={card.id}
            faction={faction}
            initials={initials(card.name)}
            className={styles.portrait}
          />
          <span className={styles.foil} aria-hidden="true" />
        </span>
        <span className={styles.plate}>
          <span className={styles.name}>{card.name}</span>
          <span className={styles.faction}>
            <FactionEmblem faction={faction} size="1.35em" />
            {card.factions.join(' · ') || style.label}
          </span>
          {card.ability != null && size !== 'sm' && (
            <span className={styles.ability} title={card.ability.rulesText}>
              {card.ability.name}
              <span className="visually-hidden">: {card.ability.rulesText}</span>
            </span>
          )}
        </span>
        <span className={styles.stats}>
          {STAT_ORDER.map((stat) => (
            <span
              key={stat}
              className={styles.gem}
              data-stance={stat}
              data-change={changes?.[stat]}
              data-doubled={doubled === stat ? 'true' : undefined}
            >
              <StanceIcon stance={stat} className={styles.gemIcon} />
              <span className="visually-hidden">{STAT_LABEL[stat]}</span>
              <span className={styles.gemValue} key={statValue(shown, stat)}>
                {statValue(shown, stat)}
              </span>
              <span className={styles.gemLabel} aria-hidden="true">
                {STAT_SHORT[stat]}
              </span>
              {doubled === stat && (
                <span className={styles.double} aria-label="counts twice">
                  ×2
                </span>
              )}
            </span>
          ))}
        </span>
      </span>
      {state === 'selected' && (
        <span className={styles.check} aria-hidden="true">
          <CheckIcon />
        </span>
      )}
      {state === 'consumed' && (
        <span className={styles.stamp} aria-hidden="true">
          Fought
        </span>
      )}
      {STATE_TEXT[state] !== '' && <span className="visually-hidden">{STATE_TEXT[state]}</span>}
      {children}
    </>
  );

  if (onSelect !== undefined) {
    return (
      <button
        type="button"
        className={classes}
        data-faction={faction}
        aria-pressed={state === 'selected'}
        aria-disabled={!interactive || undefined}
        onClick={interactive ? onSelect : undefined}
      >
        {body}
      </button>
    );
  }
  return (
    <article className={classes} data-faction={faction} aria-label={`${card.name}, ${style.label}`}>
      {body}
    </article>
  );
}
