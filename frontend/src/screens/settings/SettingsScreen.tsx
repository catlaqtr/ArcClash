import { useState } from 'react';

import { useServices } from '../../app/servicesContext';
import { PlaqueButton } from '../../components/Plaque';
import { Segmented } from '../../components/Segmented';
import {
  usePresentation,
  type MotionPreference,
  type ReplaySpeed,
} from '../../settings/presentationSettings';
import page from '../page.module.css';
import styles from './Settings.module.css';

const MOTION: readonly { value: MotionPreference; label: string }[] = [
  { value: 'system', label: 'Follow the system' },
  { value: 'reduced', label: 'Reduced' },
  { value: 'full', label: 'Full' },
];

const SPEED: readonly { value: ReplaySpeed; label: string }[] = [
  { value: 1, label: '1×' },
  { value: 2, label: '2×' },
  { value: 'instant', label: 'Instant' },
];

/** `/settings`: presentation preferences and the matches stored in this browser. */
export function SettingsScreen() {
  const services = useServices();
  const presentation = usePresentation();
  const [confirming, setConfirming] = useState(false);
  const [forgotten, setForgotten] = useState(false);
  const stored = services.index.list().length;

  return (
    <div className={`${page.scene} ${styles.settings}`}>
      <header className={page.header}>
        <p className={page.eyebrow}>Settings</p>
        <h1 className={page.title}>Settings</h1>
        <p className={page.lede}>Stored in this browser only.</p>
      </header>

      <section className={styles.panel} aria-labelledby="animation-title">
        <h2 id="animation-title" className={styles.panelTitle}>
          Animation
        </h2>
        <Segmented
          legend="Motion"
          options={MOTION}
          value={presentation.motion}
          onChange={presentation.setMotion}
        />
        <p className={page.caption}>
          Reduced motion turns every duel step into an instant change with a short fade.
          {presentation.motion === 'system' &&
            (presentation.reducedMotion
              ? ' Your system currently asks for reduced motion.'
              : ' Your system currently allows full motion.')}
        </p>
        <Segmented
          legend="Duel replay speed"
          options={SPEED}
          value={presentation.speed}
          onChange={presentation.setSpeed}
        />
        <p className={page.caption}>
          Instant shows each duel&apos;s result at once; the step log still lists every effect.
        </p>
      </section>

      <section className={styles.panel} aria-labelledby="data-title">
        <h2 id="data-title" className={styles.panelTitle}>
          Stored matches
        </h2>
        <p className={page.caption}>
          This browser keeps the keys to {stored} match{stored === 1 ? '' : 'es'} so you can
          continue them after a restart. They are kept in local storage for local development only;
          anyone using this browser profile can open them. The matches themselves stay on the
          server.
        </p>
        {forgotten && (
          <p className={styles.done} role="status">
            Every stored match and key was forgotten.
          </p>
        )}
        {confirming ? (
          <div className={styles.confirm} role="group" aria-label="Forget all matches?">
            <p className={styles.confirmText}>
              Forget every match in this browser? They can never be opened here again.
            </p>
            <PlaqueButton
              onClick={() => {
                services.forgetAll();
                setConfirming(false);
                setForgotten(true);
              }}
            >
              Forget all
            </PlaqueButton>
            <PlaqueButton
              variant="primary"
              onClick={() => {
                setConfirming(false);
              }}
            >
              Keep them
            </PlaqueButton>
          </div>
        ) : (
          <div>
            <PlaqueButton
              disabled={stored === 0}
              onClick={() => {
                setForgotten(false);
                setConfirming(true);
              }}
            >
              Forget all matches
            </PlaqueButton>
          </div>
        )}
      </section>
    </div>
  );
}
