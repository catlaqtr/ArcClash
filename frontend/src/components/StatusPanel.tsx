import type { ReactNode } from 'react';

import { ArcSigil } from '../art/ArcSigil';
import styles from './StatusPanel.module.css';

export type StatusTone = 'loading' | 'info' | 'warning' | 'error';

/**
 * A centred message for whole-screen states: loading, waiting for the server, a lost match or an
 * error. `loading` spins the sigil (a decorative animation that reduced motion stops) and is
 * announced politely; errors are announced as alerts.
 */
export function StatusPanel({
  tone,
  title,
  children,
  actions,
  headingLevel = 1,
}: {
  tone: StatusTone;
  title: string;
  children?: ReactNode;
  actions?: ReactNode;
  headingLevel?: 1 | 2;
}) {
  const Heading = headingLevel === 1 ? 'h1' : 'h2';
  return (
    <section
      className={styles.panel}
      data-tone={tone}
      role={tone === 'error' ? 'alert' : 'status'}
      aria-busy={tone === 'loading' || undefined}
    >
      <span className={styles.sigil} aria-hidden="true">
        <ArcSigil size={56} />
      </span>
      <Heading className={styles.title}>{title}</Heading>
      {children !== undefined && <div className={styles.body}>{children}</div>}
      {actions !== undefined && <div className={styles.actions}>{actions}</div>}
    </section>
  );
}
