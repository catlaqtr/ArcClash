import { motion } from 'motion/react';

import styles from './PowerMeter.module.css';

export type PowerPart = 'ATTACK' | 'DEFENSE' | 'SPEED' | 'STANCE' | 'COUNTER' | 'DIRECT';

export interface PowerSegment {
  readonly part: PowerPart;
  readonly value: number;
  readonly label: string;
}

/**
 * The Duel Power build-up as stacked segments. Values and the total come from the server's
 * resolution steps; the meter only draws them (widths are relative to `scale`).
 */
export function PowerMeter({
  segments,
  total,
  scale = 50,
  align = 'start',
  label = 'Duel Power',
  emphasis = false,
}: {
  segments: readonly PowerSegment[];
  total: number | null;
  scale?: number;
  align?: 'start' | 'end';
  label?: string;
  emphasis?: boolean;
}) {
  const visible = segments.filter((s) => s.value > 0);
  return (
    <div className={`${styles.meter} ${emphasis ? styles.emphasis : ''}`} data-align={align}>
      <div className={styles.head}>
        <span className={styles.label}>{label}</span>
        <motion.span
          key={total ?? 'none'}
          className={styles.total}
          initial={{ scale: 1.5, opacity: 0.3 }}
          animate={{ scale: 1, opacity: 1 }}
          transition={{ type: 'spring', stiffness: 380, damping: 18 }}
        >
          {total ?? '–'}
        </motion.span>
      </div>
      <div className={styles.track} role="list" aria-label={`${label} parts`}>
        {visible.map((segment) => (
          <motion.span
            key={segment.part}
            role="listitem"
            className={styles.segment}
            data-part={segment.part}
            initial={{ width: 0 }}
            animate={{ width: `${Math.min(100, (segment.value / scale) * 100).toFixed(2)}%` }}
            transition={{ duration: 0.5, ease: [0.2, 0.8, 0.2, 1] }}
            aria-label={`${segment.label} ${segment.value}`}
          >
            <span className={styles.value}>{segment.value}</span>
          </motion.span>
        ))}
      </div>
    </div>
  );
}
