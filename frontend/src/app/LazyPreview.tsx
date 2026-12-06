import { lazy, Suspense } from 'react';

// The visual preview (F2 checkpoint) is its own chunk; it needs no backend.
const PreviewApp = lazy(() =>
  import('../preview/PreviewApp').then((m) => ({ default: m.PreviewApp })),
);

/** `/preview/*`: the demonstration scenes, loaded on demand. */
export function LazyPreview() {
  return (
    <Suspense fallback={null}>
      <PreviewApp />
    </Suspense>
  );
}
