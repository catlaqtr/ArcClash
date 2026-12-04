import { render, screen } from '@testing-library/react';
import { userEvent } from '@testing-library/user-event';
import { useState } from 'react';
import { describe, expect, it } from 'vitest';

import type { Stance } from '../api/schemas';
import { StancePicker } from './StancePicker';

function Harness({
  initial = null,
  disabled = false,
}: {
  initial?: Stance | null;
  disabled?: boolean;
}) {
  const [value, setValue] = useState<Stance | null>(initial);
  return <StancePicker value={value} onChange={setValue} disabled={disabled} />;
}

describe('StancePicker', () => {
  it('is a radio group that names what each stance beats', () => {
    render(<Harness />);
    expect(screen.getByRole('radiogroup', { name: 'Stance' })).toBeInTheDocument();
    expect(screen.getByRole('radio', { name: /Attack.*Beats Speed/ })).toBeInTheDocument();
    expect(screen.getByRole('radio', { name: /Speed.*Beats Defense/ })).toBeInTheDocument();
    expect(screen.getByRole('radio', { name: /Defense.*Beats Attack/ })).toBeInTheDocument();
  });

  it('selects with a click and moves with arrow, Home and End keys (one tab stop)', async () => {
    const user = userEvent.setup();
    render(<Harness />);
    const attack = screen.getByRole('radio', { name: /^Attack/ });
    expect(attack).toHaveAttribute('tabindex', '0');
    expect(screen.getByRole('radio', { name: /^Speed/ })).toHaveAttribute('tabindex', '-1');

    await user.click(attack);
    expect(attack).toHaveAttribute('aria-checked', 'true');

    await user.keyboard('{ArrowRight}');
    const defense = screen.getByRole('radio', { name: /^Defense/ });
    expect(defense).toHaveAttribute('aria-checked', 'true');
    expect(defense).toHaveFocus();

    await user.keyboard('{End}');
    expect(screen.getByRole('radio', { name: /^Speed/ })).toHaveAttribute('aria-checked', 'true');
    await user.keyboard('{ArrowRight}');
    expect(screen.getByRole('radio', { name: /^Attack/ })).toHaveAttribute('aria-checked', 'true');
    await user.keyboard('{ArrowLeft}');
    expect(screen.getByRole('radio', { name: /^Speed/ })).toHaveAttribute('aria-checked', 'true');
    await user.keyboard('{Home}');
    expect(screen.getByRole('radio', { name: /^Attack/ })).toHaveAttribute('aria-checked', 'true');
  });

  it('cannot change while disabled', async () => {
    const user = userEvent.setup();
    render(<Harness initial="SPEED" disabled />);
    await user.click(screen.getByRole('radio', { name: /^Attack/ }));
    expect(screen.getByRole('radio', { name: /^Speed/ })).toHaveAttribute('aria-checked', 'true');
  });
});
