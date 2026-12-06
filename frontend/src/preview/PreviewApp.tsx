import { lazy, Suspense, useEffect, useRef } from 'react';
import { Link, NavLink, Route, Routes, useLocation } from 'react-router';

import { ArcSigil } from '../art/ArcSigil';
import { Segmented } from '../components/Segmented';
import shell from '../app/Shell.module.css';
import { usePresentation, type MotionPreference } from '../settings/presentationSettings';
import styles from './PreviewApp.module.css';

const MenuScene = lazy(() => import('./scenes/MenuScene').then((m) => ({ default: m.MenuScene })));
const CardsScene = lazy(() =>
  import('./scenes/CardsScene').then((m) => ({ default: m.CardsScene })),
);
const DraftScene = lazy(() =>
  import('./scenes/DraftScene').then((m) => ({ default: m.DraftScene })),
);
const BattlefieldScene = lazy(() =>
  import('./scenes/BattlefieldScene').then((m) => ({ default: m.BattlefieldScene })),
);
const DuelScene = lazy(() => import('./scenes/DuelScene').then((m) => ({ default: m.DuelScene })));

const SCENES = [
  { to: '/preview', label: 'Menu', end: true },
  { to: '/preview/cards', label: 'Cards', end: false },
  { to: '/preview/draft', label: 'Draft', end: false },
  { to: '/preview/battlefield', label: 'Battlefield', end: false },
  { to: '/preview/duel', label: 'Duel', end: false },
] as const;

const MOTION_OPTIONS = [
  { value: 'system', label: 'System' },
  { value: 'reduced', label: 'Reduced' },
  { value: 'full', label: 'Full' },
] as const satisfies readonly { value: MotionPreference; label: string }[];

/**
 * The F2 visual checkpoint at /preview: every scene renders demonstration data (content snapshot
 * and stored backend resolutions). A real match always renders the server's match view.
 */
export function PreviewApp() {
  const settings = usePresentation();
  const { pathname } = useLocation();
  const navRef = useRef<HTMLElement>(null);

  // On narrow screens the tabs scroll sideways: keep the current one in view, moving only the strip.
  useEffect(() => {
    const nav = navRef.current;
    const active = nav?.querySelector<HTMLElement>('[aria-current="page"]');
    if (nav === null || active === null || active === undefined) {
      return;
    }
    const tab = active.getBoundingClientRect();
    const strip = nav.getBoundingClientRect();
    if (tab.left < strip.left || tab.right > strip.right - 32) {
      nav.scrollLeft += tab.left - strip.left - 24;
    }
  }, [pathname]);

  return (
    <div className={shell.shell}>
      <a className={shell.skip} href="#preview-main">
        Skip to content
      </a>
      <header className={shell.topbar}>
        <Link to="/preview" className={shell.brand}>
          <ArcSigil size={34} />
          <span className={shell.wordmark}>ArcClash</span>
          <span className="visually-hidden">: visual preview</span>
        </Link>
        <nav ref={navRef} className={shell.nav} aria-label="Preview scenes">
          {SCENES.map((scene) => (
            <NavLink key={scene.to} to={scene.to} end={scene.end} className={shell.tab}>
              {scene.label}
            </NavLink>
          ))}
        </nav>
        <div className={shell.tools}>
          <span
            className={styles.demo}
            title="Every scene uses demonstration data. Real matches show the server's results."
          >
            <span className={styles.demoDot} aria-hidden="true" />
            <span className={styles.demoLong}>Demonstration data</span>
            <span className={styles.demoShort}>Demo data</span>
          </span>
          <Segmented
            legend="Motion"
            options={MOTION_OPTIONS}
            value={settings.motion}
            onChange={settings.setMotion}
          />
        </div>
      </header>
      <main id="preview-main" className={shell.main} tabIndex={-1}>
        <Suspense fallback={<p className={shell.loading}>Shuffling the deck…</p>}>
          <Routes>
            <Route index element={<MenuScene />} />
            <Route path="cards" element={<CardsScene />} />
            <Route path="draft" element={<DraftScene />} />
            <Route path="battlefield" element={<BattlefieldScene />} />
            <Route path="duel" element={<DuelScene />} />
            <Route path="*" element={<MenuScene />} />
          </Routes>
        </Suspense>
      </main>
      <footer className={shell.footer}>
        Visual preview of ArcClash. Demonstration states only: a match always shows the
        server&apos;s authoritative results. All art is original procedural placeholder art.
      </footer>
    </div>
  );
}
