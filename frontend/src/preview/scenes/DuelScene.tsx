import { useState } from 'react';

import type { PlayerSide } from '../../api/schemas';
import { Segmented } from '../../components/Segmented';
import { DuelStage } from '../../duel/DuelStage';
import { DEMO_DUELS, magicLook } from '../demoData';
import scene from '../../screens/page.module.css';
import styles from './DuelScene.module.css';

const SEATS = [
  { value: 'PLAYER_ONE', label: 'Player one' },
  { value: 'PLAYER_TWO', label: 'Player two' },
] as const satisfies readonly { value: PlayerSide; label: string }[];

const FIXTURE_NOTE = 'Test fixture only: character abilities are not in the game';

export function DuelScene() {
  const first = DEMO_DUELS[0];
  const [duelId, setDuelId] = useState<string>(first?.id ?? '');
  const [seat, setSeat] = useState<PlayerSide>('PLAYER_TWO');
  const demo = DEMO_DUELS.find((d) => d.id === duelId) ?? first;
  if (demo === undefined) {
    return null;
  }
  const hasFixtureSources = demo.fixtureSources.size > 0;

  return (
    <div className={`${scene.scene} ${styles.duel}`}>
      <header className={styles.head}>
        <div className={scene.header}>
          <p className={scene.eyebrow}>Duel resolution · replay</p>
          <h1 className={scene.title}>{demo.title}</h1>
          <p className={scene.lede}>
            A stored backend resolution, replayed step by step. Every value comes from the stored
            steps; the client computes nothing.
          </p>
        </div>
        <div className={styles.pickers}>
          <Segmented
            legend="Stored duel"
            options={DEMO_DUELS.map((d) => ({ value: d.id, label: d.ruleset }))}
            value={demo.id}
            onChange={setDuelId}
          />
          <Segmented legend="Watch as" options={SEATS} value={seat} onChange={setSeat} />
        </div>
      </header>

      <p className={`${scene.demoNote} ${styles.badge}`}>
        Demonstration · stored backend fixture <code>{demo.file}</code> ({demo.ruleset})
        {hasFixtureSources && ' · includes test-only fixture sources'}
      </p>

      <DuelStage
        key={`${demo.id}:${seat}`}
        duel={demo.duel}
        you={seat}
        opponentLabel="CPU"
        magicLook={magicLook}
        annotate={(chip) =>
          chip.source !== null && demo.fixtureSources.has(chip.source) ? FIXTURE_NOTE : null
        }
      />

      <aside className={styles.about} aria-labelledby="about-title">
        <h2 id="about-title" className={styles.aboutTitle}>
          What this replay shows
        </h2>
        <ul className={styles.shows}>
          {demo.shows.map((line) => (
            <li key={line}>{line}</li>
          ))}
        </ul>
        {hasFixtureSources && (
          <p className={styles.warning}>
            The stance change and counter cancel in this fixture come from &ldquo;Fixture
            Ability&rdquo; and &ldquo;Fixture Cancel&rdquo;, test-only sources that exercise the
            engine. Character abilities are not part of the game.
          </p>
        )}
      </aside>
    </div>
  );
}
