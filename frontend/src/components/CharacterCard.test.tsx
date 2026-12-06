import { render, screen } from '@testing-library/react';
import { userEvent } from '@testing-library/user-event';
import { describe, expect, it, vi } from 'vitest';

import type { Card } from '../api/schemas';
import { CharacterCard } from './CharacterCard';

const card: Card = {
  id: 'ninja_mist_runner',
  name: 'Mist Runner',
  factions: ['Ninja'],
  attack: 6,
  defense: 5,
  speed: 10,
};

describe('CharacterCard', () => {
  it('shows the name, faction and the three stats with text labels', () => {
    render(<CharacterCard card={card} />);
    const article = screen.getByRole('article', { name: 'Mist Runner, Ninja' });
    expect(article).toHaveTextContent('Attack6');
    expect(article).toHaveTextContent('Defense5');
    expect(article).toHaveTextContent('Speed10');
  });

  it('shows server-provided duel stats instead of the printed ones', () => {
    render(<CharacterCard card={card} stats={{ attack: 7, defense: 5, speed: 12 }} />);
    expect(screen.getByRole('article')).toHaveTextContent('Speed12');
  });

  it('is a toggle button when selectable and reports selection', async () => {
    const user = userEvent.setup();
    const onSelect = vi.fn();
    const { rerender } = render(<CharacterCard card={card} onSelect={onSelect} />);
    const button = screen.getByRole('button', { name: /Mist Runner/ });
    expect(button).toHaveAttribute('aria-pressed', 'false');
    await user.click(button);
    expect(onSelect).toHaveBeenCalledTimes(1);

    rerender(<CharacterCard card={card} onSelect={onSelect} state="selected" />);
    expect(screen.getByRole('button', { name: /Mist Runner/ })).toHaveAttribute(
      'aria-pressed',
      'true',
    );
  });

  it('cannot be chosen once fought or while unavailable, and says why', async () => {
    const user = userEvent.setup();
    const onSelect = vi.fn();
    const { rerender } = render(<CharacterCard card={card} onSelect={onSelect} state="consumed" />);
    const fought = screen.getByRole('button', { name: /Already fought this set/ });
    expect(fought).toHaveAttribute('aria-disabled', 'true');
    await user.click(fought);

    rerender(<CharacterCard card={card} onSelect={onSelect} state="disabled" />);
    const unavailable = screen.getByRole('button', { name: /Unavailable/ });
    expect(unavailable).toHaveAttribute('aria-disabled', 'true');
    await user.click(unavailable);
    expect(onSelect).not.toHaveBeenCalled();
  });
});
