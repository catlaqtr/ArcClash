import { useEffect, useRef } from 'react';
import { Link, NavLink, Outlet, useLocation } from 'react-router';

import { ArcSigil } from '../art/ArcSigil';
import shell from './Shell.module.css';
import { useOnline } from './useOnline';

const NAV = [
  { to: '/', label: 'Play', end: true },
  { to: '/deck', label: 'Starter deck', end: false },
  { to: '/decks', label: 'Decks', end: false },
  { to: '/history', label: 'History', end: false },
  { to: '/settings', label: 'Settings', end: false },
] as const;

/** The frame around every game screen: brand, navigation, connection state and content. */
export function AppShell() {
  const online = useOnline();
  const { pathname } = useLocation();
  const mainRef = useRef<HTMLElement>(null);
  const firstRender = useRef(true);

  // A new screen starts at the top; keyboard and screen-reader users land on the content.
  useEffect(() => {
    if (firstRender.current) {
      firstRender.current = false;
      return;
    }
    window.scrollTo({ top: 0 });
    mainRef.current?.focus({ preventScroll: true });
  }, [pathname]);

  return (
    <div className={shell.shell}>
      <a className={shell.skip} href="#main">
        Skip to content
      </a>
      <header className={shell.topbar}>
        <Link to="/" className={shell.brand}>
          <ArcSigil size={34} />
          <span className={shell.wordmark}>ArcClash</span>
          <span className="visually-hidden">: main menu</span>
        </Link>
        <nav className={shell.nav} aria-label="Main">
          {NAV.map((item) => (
            <NavLink key={item.to} to={item.to} end={item.end} className={shell.tab}>
              {item.label}
            </NavLink>
          ))}
        </nav>
        <div className={shell.tools}>
          <span className={shell.connection} data-state={online ? 'online' : 'offline'}>
            <span className={shell.connectionDot} aria-hidden="true" />
            {online ? 'Online' : 'Offline'}
          </span>
        </div>
      </header>
      {!online && (
        <p className={shell.offline} role="status">
          You are offline. Your matches are safe on the server; this page reloads them when the
          connection returns.
        </p>
      )}
      <main id="main" ref={mainRef} className={shell.main} tabIndex={-1}>
        <Outlet />
      </main>
      <footer className={shell.footer}>
        ArcClash · local development build. The server decides every result; this browser keeps only
        the keys to your matches. All art is original procedural placeholder art.
      </footer>
    </div>
  );
}
