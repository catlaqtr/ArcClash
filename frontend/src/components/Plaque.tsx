import type { ButtonHTMLAttributes, ReactNode } from 'react';
import { Link } from 'react-router';

import styles from './Plaque.module.css';

export type PlaqueVariant = 'primary' | 'secondary';

const classes = (variant: PlaqueVariant, size: 'md' | 'lg', className?: string) =>
  [styles.plaque, styles[variant], styles[size], className ?? ''].join(' ');

/** The game's command button: a gilded, chamfered plaque. Primary is the one main action. */
export function PlaqueButton({
  variant = 'secondary',
  size = 'md',
  className,
  children,
  ...rest
}: ButtonHTMLAttributes<HTMLButtonElement> & { variant?: PlaqueVariant; size?: 'md' | 'lg' }) {
  return (
    <button type="button" {...rest} className={classes(variant, size, className)}>
      <span className={styles.label}>{children}</span>
    </button>
  );
}

/** A navigation link that looks like a plaque button. */
export function PlaqueLink({
  to,
  variant = 'secondary',
  size = 'md',
  className,
  children,
}: {
  to: string;
  variant?: PlaqueVariant;
  size?: 'md' | 'lg';
  className?: string;
  children: ReactNode;
}) {
  return (
    <Link to={to} className={classes(variant, size, className)}>
      <span className={styles.label}>{children}</span>
    </Link>
  );
}
