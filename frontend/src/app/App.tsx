import { useState } from 'react';
import { RouterProvider } from 'react-router';

import { PresentationProvider } from '../settings/PresentationProvider';
import { createRouter } from './router';
import type { Services } from './services';
import { ServicesProvider } from './ServicesProvider';

export function App({ services }: { services: Services }) {
  const [router] = useState(createRouter);
  return (
    <ServicesProvider services={services}>
      <PresentationProvider>
        <RouterProvider router={router} />
      </PresentationProvider>
    </ServicesProvider>
  );
}
