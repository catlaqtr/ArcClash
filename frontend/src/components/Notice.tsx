import type { ReactNode } from 'react';

import styles from './Notice.module.css';

/**
 * A slim message inside a screen: a reconnect notice, the result of a command or a hint. Errors
 * and warnings are alerts; information is a polite status.
 */
export function Notice({
  tone,
  children,
  action,
  onDismiss,
  className,
}: {
  tone: 'info' | 'warning' | 'error';
  children: ReactNode;
  action?: ReactNode;
  onDismiss?: () => void;
  className?: string;
}) {
  return (
    <div
      className={`${styles.notice} ${className ?? ''}`}
      data-tone={tone}
      role={tone === 'info' ? 'status' : 'alert'}
    >
      <span className={styles.mark} aria-hidden="true" />
      <span className={styles.text}>{children}</span>
      {action}
      {onDismiss !== undefined && (
        <button type="button" className={styles.dismiss} onClick={onDismiss}>
          Dismiss
        </button>
      )}
    </div>
  );
}
