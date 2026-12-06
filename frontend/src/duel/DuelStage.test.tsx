import { render, screen, waitFor, within } from '@testing-library/react';
import { userEvent } from '@testing-library/user-event';
import { describe, expect, it } from 'vitest';

import { DEMO_DUELS } from '../preview/demoData';
import { SETTINGS_KEY } from '../settings/presentationSettings';
import { PresentationProvider } from '../settings/PresentationProvider';
import { DuelStage } from './DuelStage';

const v2 = DEMO_DUELS.find((d) => d.file === 'resolution-v2.json');
if (v2 === undefined) {
  throw new Error('missing v2 demo');
}
const duel = v2.duel;

function renderStage(speed: 1 | 2 | 'instant', you: 'PLAYER_ONE' | 'PLAYER_TWO') {
  window.localStorage.setItem(SETTINGS_KEY, JSON.stringify({ motion: 'reduced', speed }));
  return render(
    <PresentationProvider>
      <DuelStage duel={duel} you={you} opponentLabel="CPU" />
    </PresentationProvider>,
  );
}

describe('DuelStage', () => {
  it('shows the stored result at once with instant replay', () => {
    renderStage('instant', 'PLAYER_TWO');
    const stage = screen.getByRole('region', { name: 'Duel 1 resolution' });
    expect(within(stage).getByText('Victory')).toBeInTheDocument();
    expect(within(stage).getAllByText('40').length).toBeGreaterThan(0);
    expect(within(stage).getAllByText('25').length).toBeGreaterThan(0);
    expect(screen.getByRole('button', { name: 'Skip to the result' })).toBeDisabled();
    expect(screen.getByText(/Resolution log · 15\/15/)).toBeInTheDocument();
  });

  it('presents the same stored result as a defeat from the other seat', () => {
    renderStage('instant', 'PLAYER_ONE');
    expect(screen.getByText('Defeat')).toBeInTheDocument();
    expect(screen.queryByText('Victory')).not.toBeInTheDocument();
  });

  it('starts hidden at normal speed and skips to the stored result', async () => {
    const user = userEvent.setup();
    renderStage(1, 'PLAYER_TWO');
    expect(screen.queryByText('Victory')).not.toBeInTheDocument();
    expect(screen.getByText(/Resolution log · 0\/15/)).toBeInTheDocument();

    await user.click(screen.getByRole('button', { name: 'Skip to the result' }));
    expect(await screen.findByText('Victory')).toBeInTheDocument();
    expect(screen.getByText(/Resolution log · 15\/15/)).toBeInTheDocument();
  });

  it('lets the viewer step back to any logged step', async () => {
    const user = userEvent.setup();
    renderStage('instant', 'PLAYER_TWO');
    const log = screen.getByRole('list', { name: 'Resolution steps' });
    // Step 3: Spell Shield protects Iron Guard; the outcome is not shown yet at that point.
    const steps = within(log).getAllByRole('button');
    expect(steps).toHaveLength(15);
    await user.click(steps[2]!);
    await waitFor(() => {
      expect(screen.queryByText('Victory')).not.toBeInTheDocument();
    });
    expect(screen.getByRole('button', { name: 'Play' })).toBeInTheDocument();
  });

  it('labels test-only sources when asked to', () => {
    window.localStorage.setItem(SETTINGS_KEY, JSON.stringify({ speed: 'instant' }));
    render(
      <PresentationProvider>
        <DuelStage
          duel={duel}
          you="PLAYER_TWO"
          annotate={(chip) => (chip.source === 'Fixture Ability' ? 'Test fixture only' : null)}
        />
      </PresentationProvider>,
    );
    expect(screen.getAllByText(/Test fixture only/).length).toBeGreaterThan(0);
  });
});
