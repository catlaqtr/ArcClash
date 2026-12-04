import { lazy, Suspense } from 'react';
import { createBrowserRouter, RouterProvider } from 'react-router';

import { DevHome } from '../screens/DevHome';
import { PresentationProvider } from '../settings/PresentationProvider';
import type { Services } from './services';
import { ServicesProvider } from './ServicesProvider';

// The visual preview (F2 checkpoint) is its own chunk; it needs no backend.
const PreviewApp = lazy(() =>
  import('../preview/PreviewApp').then((m) => ({ default: m.PreviewApp })),
);

const router = createBrowserRouter([
  { path: '/', element: <DevHome /> },
  {
    path: '/preview/*',
    element: (
      <Suspense fallback={null}>
        <PreviewApp />
      </Suspense>
    ),
  },
  { path: '*', element: <DevHome /> },
]);

export function App({ services }: { services: Services }) {
  return (
    <ServicesProvider services={services}>
      <PresentationProvider>
        <RouterProvider router={router} />
      </PresentationProvider>
    </ServicesProvider>
  );
}
