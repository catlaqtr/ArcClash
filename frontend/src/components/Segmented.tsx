import { useId } from 'react';

import styles from './Segmented.module.css';

export interface SegmentOption<T extends string | number> {
  readonly value: T;
  readonly label: string;
}

/**
 * A small set of mutually exclusive choices built from native radio buttons, so the keyboard
 * behaviour (Tab into the group, arrows to move) is the browser's own.
 */
export function Segmented<T extends string | number>({
  legend,
  options,
  value,
  onChange,
  hideLegend = false,
  className,
}: {
  legend: string;
  options: readonly SegmentOption<T>[];
  value: T;
  onChange: (value: T) => void;
  hideLegend?: boolean;
  className?: string;
}) {
  const name = useId();
  return (
    <fieldset className={`${styles.group} ${className ?? ''}`}>
      <legend className={hideLegend ? 'visually-hidden' : styles.legend}>{legend}</legend>
      <span className={styles.track}>
        {options.map((option) => (
          <label key={String(option.value)} className={styles.option}>
            <input
              type="radio"
              className={styles.input}
              name={name}
              checked={option.value === value}
              onChange={() => {
                onChange(option.value);
              }}
            />
            <span className={styles.text}>{option.label}</span>
          </label>
        ))}
      </span>
    </fieldset>
  );
}
