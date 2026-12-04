import type { BattlefieldEvent } from './types';
import { EventArt } from '../art/EventArt';
import styles from './EventCard.module.css';

/** A landscape battlefield event card. */
export function EventCard({
  event,
  size = 'md',
  onSelect,
  selected = false,
  className,
}: {
  event: BattlefieldEvent;
  size?: 'sm' | 'md' | 'lg';
  onSelect?: () => void;
  selected?: boolean;
  className?: string;
}) {
  const body = (
    <>
      <span className={styles.frame} aria-hidden="true" />
      <span className={styles.inner}>
        <EventArt eventId={event.id} className={styles.art} />
        <span className={styles.shade} aria-hidden="true" />
        <span className={styles.text}>
          <span className={styles.kicker}>Battlefield event</span>
          <span className={styles.name}>{event.name}</span>
          <span className={styles.description}>{event.description}</span>
        </span>
      </span>
    </>
  );
  const classes = `${styles.card} ${styles[size]} ${selected ? styles.selected : ''} ${onSelect ? styles.interactive : ''} ${className ?? ''}`;
  return onSelect ? (
    <button type="button" className={classes} aria-pressed={selected} onClick={onSelect}>
      {body}
    </button>
  ) : (
    <article className={classes} aria-label={`Battlefield event: ${event.name}`}>
      {body}
    </article>
  );
}
