import { lazy, Suspense } from 'react';

import { StatusPanel } from '../components/StatusPanel';

// E6: the deck builder and collection are their own chunk, loaded when first opened.
const load = () => import('../screens/decks/routes');
const DecksScreen = lazy(() => load().then((m) => ({ default: m.DecksScreen })));
const DeckEditorScreen = lazy(() => load().then((m) => ({ default: m.DeckEditorScreen })));
const CollectionScreen = lazy(() => load().then((m) => ({ default: m.CollectionScreen })));

const loading = (
  <StatusPanel tone="loading" title="Opening the deck builder…">
    <p>Loading the collection screens.</p>
  </StatusPanel>
);

export function LazyDecks() {
  return (
    <Suspense fallback={loading}>
      <DecksScreen />
    </Suspense>
  );
}

export function LazyDeckEditor() {
  return (
    <Suspense fallback={loading}>
      <DeckEditorScreen />
    </Suspense>
  );
}

export function LazyCollection() {
  return (
    <Suspense fallback={loading}>
      <CollectionScreen />
    </Suspense>
  );
}
