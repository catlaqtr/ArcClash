import { useRef, type KeyboardEvent } from 'react';

import type { Stance } from '../api/schemas';
import { StanceIcon } from '../art/Icons';
import styles from './StancePicker.module.css';
import { BEATS, STANCES, STANCE_LABEL } from './stances';

/**
 * Attack / Defense / Speed as a radio group: arrow keys move and select, Tab leaves the group.
 * Each option shows its icon, label and what it beats, so colour is never the only cue.
 */
export function StancePicker({
  value,
  onChange,
  disabled = false,
  label = 'Stance',
}: {
  value: Stance | null;
  onChange: (stance: Stance) => void;
  disabled?: boolean;
  label?: string;
}) {
  const refs = useRef<(HTMLButtonElement | null)[]>([]);
  const focusIndex = value === null ? 0 : STANCES.indexOf(value);

  const onKeyDown = (event: KeyboardEvent<HTMLDivElement>) => {
    const current = refs.current.findIndex((el) => el === document.activeElement);
    if (current < 0) {
      return;
    }
    let next: number;
    if (event.key === 'ArrowRight' || event.key === 'ArrowDown') {
      next = (current + 1) % STANCES.length;
    } else if (event.key === 'ArrowLeft' || event.key === 'ArrowUp') {
      next = (current + STANCES.length - 1) % STANCES.length;
    } else if (event.key === 'Home') {
      next = 0;
    } else if (event.key === 'End') {
      next = STANCES.length - 1;
    } else {
      return;
    }
    event.preventDefault();
    const stance = STANCES[next];
    if (stance !== undefined) {
      refs.current[next]?.focus();
      onChange(stance);
    }
  };

  return (
    <div
      className={styles.group}
      role="radiogroup"
      aria-label={label}
      aria-disabled={disabled || undefined}
      onKeyDown={onKeyDown}
    >
      {STANCES.map((stance, index) => {
        const checked = value === stance;
        return (
          <button
            key={stance}
            ref={(el) => {
              refs.current[index] = el;
            }}
            type="button"
            role="radio"
            aria-checked={checked}
            tabIndex={index === focusIndex ? 0 : -1}
            disabled={disabled}
            className={`${styles.option} ${checked ? styles.checked : ''}`}
            data-stance={stance}
            onClick={() => {
              onChange(stance);
            }}
          >
            <span className={styles.icon}>
              <StanceIcon stance={stance} />
            </span>
            <span className={styles.text}>
              <span className={styles.name}>{STANCE_LABEL[stance]}</span>
              <span className={styles.hint}>Beats {STANCE_LABEL[BEATS[stance]]}</span>
            </span>
          </button>
        );
      })}
    </div>
  );
}
