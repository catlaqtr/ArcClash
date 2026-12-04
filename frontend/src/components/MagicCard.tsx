import type { MagicCard as MagicCardData } from '../api/schemas';
import { CheckIcon, StanceIcon } from '../art/Icons';
import type { MagicLook, MagicTone } from '../art/magicTone';
import { MagicSigil } from '../art/MagicSigil';
import type { CardSize } from './CharacterCard';
import styles from './MagicCard.module.css';

export type MagicCardState = 'idle' | 'selected' | 'used' | 'disabled';

const TONE_LABEL: Record<MagicTone, string> = {
  boon: 'Boon',
  hex: 'Hex',
  ward: 'Ward',
  warp: 'Warp',
};

export interface MagicCardProps {
  readonly card: MagicCardData;
  readonly tone?: MagicTone;
  /** The stat a single-stat card changes, shown as a badge on the art. */
  readonly stat?: MagicLook['stat'];
  readonly size?: CardSize;
  readonly state?: MagicCardState;
  readonly onSelect?: () => void;
  readonly className?: string;
}

/** A magic card: rune art, name, type line and the printed rules text. */
export function MagicCard({
  card,
  tone = 'boon',
  stat = null,
  size = 'md',
  state = 'idle',
  onSelect,
  className,
}: MagicCardProps) {
  const interactive = onSelect !== undefined && state !== 'used' && state !== 'disabled';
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
          <MagicSigil seed={card.id} tone={tone} className={styles.sigil} />
          {stat !== null && (
            <span className={styles.statBadge} data-stance={stat} aria-hidden="true">
              <StanceIcon stance={stat} />
            </span>
          )}
        </span>
        <span className={styles.name}>{card.name}</span>
        <span className={styles.type}>Magic · {TONE_LABEL[tone]}</span>
        <span className={styles.text}>{card.description}</span>
      </span>
      {state === 'selected' && (
        <span className={styles.check} aria-hidden="true">
          <CheckIcon />
        </span>
      )}
      {state === 'used' && (
        <span className={styles.stamp} aria-hidden="true">
          Used
        </span>
      )}
      {state === 'selected' && <span className="visually-hidden">Selected.</span>}
      {state === 'used' && <span className="visually-hidden">Already used this set.</span>}
      {state === 'disabled' && <span className="visually-hidden">Unavailable.</span>}
    </>
  );
  if (onSelect !== undefined) {
    return (
      <button
        type="button"
        className={classes}
        data-tone={tone}
        aria-pressed={state === 'selected'}
        aria-disabled={!interactive || undefined}
        onClick={interactive ? onSelect : undefined}
      >
        {body}
      </button>
    );
  }
  return (
    <article className={classes} data-tone={tone} aria-label={`${card.name}, magic`}>
      {body}
    </article>
  );
}
