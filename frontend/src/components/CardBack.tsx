import { ArcSigil } from '../art/ArcSigil';
import type { CardSize } from './CharacterCard';
import styles from './CardBack.module.css';

/** The back of every ArcClash card: what the opponent's hidden cards look like. */
export function CardBack({
  size = 'md',
  label = 'Hidden card',
  className,
}: {
  size?: CardSize;
  label?: string;
  className?: string;
}) {
  return (
    <div
      className={`${styles.back} ${styles[size]} ${className ?? ''}`}
      role="img"
      aria-label={label}
    >
      <span className={styles.frame} />
      <span className={styles.inner}>
        <span className={styles.lattice} />
        <span className={styles.ring} />
        <ArcSigil className={styles.sigil} size="58%" />
        <span className={styles.word}>ArcClash</span>
      </span>
    </div>
  );
}
