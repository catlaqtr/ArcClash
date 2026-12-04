import { render, screen } from '@testing-library/react';
import { userEvent } from '@testing-library/user-event';
import { afterEach, describe, expect, it } from 'vitest';

import { Segmented } from '../components/Segmented';
import { SETTINGS_KEY, usePresentation, type MotionPreference } from './presentationSettings';
import { PresentationProvider } from './PresentationProvider';

function MotionSwitch() {
  const settings = usePresentation();
  return (
    <>
      <Segmented<MotionPreference>
        legend="Motion"
        options={[
          { value: 'system', label: 'System' },
          { value: 'reduced', label: 'Reduced' },
          { value: 'full', label: 'Full' },
        ]}
        value={settings.motion}
        onChange={settings.setMotion}
      />
      <output>{settings.reducedMotion ? 'reduced' : 'full'}</output>
    </>
  );
}

afterEach(() => {
  delete document.documentElement.dataset['motion'];
});

describe('PresentationProvider', () => {
  it('follows the system by default and applies an explicit choice to the page', async () => {
    const user = userEvent.setup();
    render(
      <PresentationProvider>
        <MotionSwitch />
      </PresentationProvider>,
    );
    expect(screen.getByRole('radio', { name: 'System' })).toBeChecked();
    expect(document.documentElement.dataset['motion']).toBeUndefined();

    await user.click(screen.getByRole('radio', { name: 'Reduced' }));
    expect(document.documentElement.dataset['motion']).toBe('reduced');
    expect(screen.getByRole('status')).toHaveTextContent('reduced');
    expect(JSON.parse(window.localStorage.getItem(SETTINGS_KEY) ?? '{}')).toMatchObject({
      motion: 'reduced',
    });
  });

  it('restores the stored choice and ignores corrupt values', () => {
    window.localStorage.setItem(SETTINGS_KEY, JSON.stringify({ motion: 'full', speed: 2 }));
    const { unmount } = render(
      <PresentationProvider>
        <MotionSwitch />
      </PresentationProvider>,
    );
    expect(screen.getByRole('radio', { name: 'Full' })).toBeChecked();
    unmount();

    window.localStorage.setItem(SETTINGS_KEY, '{not json');
    render(
      <PresentationProvider>
        <MotionSwitch />
      </PresentationProvider>,
    );
    expect(screen.getByRole('radio', { name: 'System' })).toBeChecked();
  });
});
