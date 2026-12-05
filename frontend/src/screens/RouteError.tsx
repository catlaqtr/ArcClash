import { PlaqueLink } from '../components/Plaque';
import { StatusPanel } from '../components/StatusPanel';

/** Any address the app does not know. */
export function NotFound() {
  return (
    <StatusPanel
      tone="warning"
      title="Nothing here"
      actions={
        <PlaqueLink to="/" variant="primary">
          Main menu
        </PlaqueLink>
      }
    >
      <p>This page does not exist.</p>
    </StatusPanel>
  );
}

/**
 * Shown when a screen fails to render. It never prints the error itself: an error could carry
 * data that must stay off the screen. The server still holds the match, so reloading is safe.
 */
export function RouteError() {
  return (
    <main>
      <StatusPanel
        tone="error"
        title="Something went wrong"
        actions={
          <PlaqueLink to="/" variant="primary">
            Main menu
          </PlaqueLink>
        }
      >
        <p>
          This screen failed to display. Your matches are safe on the server: reload the page or
          return to the main menu.
        </p>
      </StatusPanel>
    </main>
  );
}
