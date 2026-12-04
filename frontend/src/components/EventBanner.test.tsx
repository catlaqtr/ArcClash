import { render, screen, waitFor } from '@testing-library/react';
import { userEvent } from '@testing-library/user-event';
import { describe, expect, it, vi } from 'vitest';

import { EventBanner } from './EventBanner';
import type { BattlefieldEvent } from './types';

const festival: BattlefieldEvent = {
  id: 'wind-festival',
  name: 'Wind Festival',
  description: 'Ninja fighters gain +1 SPD.',
};

describe('EventBanner', () => {
  it('announces the event through a polite live region while shown', () => {
    const { rerender } = render(<EventBanner event={festival} visible={false} label="Duel 3" />);
    const live = document.querySelector('[aria-live="polite"]');
    expect(live).toHaveTextContent('');

    rerender(<EventBanner event={festival} visible label="Duel 3" />);
    expect(live).toHaveTextContent('Duel 3: Wind Festival. Ninja fighters gain +1 SPD.');
  });

  it('can be dismissed at once with the Dismiss button', async () => {
    const onDismiss = vi.fn();
    render(<EventBanner event={festival} visible onDismiss={onDismiss} />);

    await userEvent.click(
      await screen.findByRole('button', { name: 'Dismiss the event announcement' }),
    );
    expect(onDismiss).toHaveBeenCalledTimes(1);
  });

  it('can be dismissed with Escape, and stops listening once hidden', async () => {
    const onDismiss = vi.fn();
    const { rerender } = render(<EventBanner event={festival} visible onDismiss={onDismiss} />);

    await userEvent.keyboard('{Escape}');
    expect(onDismiss).toHaveBeenCalledTimes(1);

    rerender(<EventBanner event={festival} visible={false} onDismiss={onDismiss} />);
    await userEvent.keyboard('{Escape}');
    expect(onDismiss).toHaveBeenCalledTimes(1);
  });

  it('can be dismissed by clicking the announcement itself', async () => {
    const onDismiss = vi.fn();
    render(<EventBanner event={festival} visible onDismiss={onDismiss} />);

    await userEvent.click(screen.getByText('Wind Festival'));
    expect(onDismiss).toHaveBeenCalledTimes(1);
  });

  it('offers no dismiss control when the caller does not allow it', async () => {
    render(<EventBanner event={festival} visible />);
    expect(screen.queryByRole('button')).toBeNull();
    await userEvent.keyboard('{Escape}');
    await waitFor(() => {
      expect(screen.getByText('Wind Festival')).toBeInTheDocument();
    });
  });
});
