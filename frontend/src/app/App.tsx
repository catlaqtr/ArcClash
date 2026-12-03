import { createBrowserRouter, RouterProvider } from 'react-router';

import { DevHome } from '../screens/DevHome';
import type { Services } from './services';
import { ServicesProvider } from './ServicesProvider';

const router = createBrowserRouter([
  { path: '/', element: <DevHome /> },
  { path: '*', element: <DevHome /> },
]);

export function App({ services }: { services: Services }) {
  return (
    <ServicesProvider services={services}>
      <RouterProvider router={router} />
    </ServicesProvider>
  );
}
