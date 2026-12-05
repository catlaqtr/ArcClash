import { createBrowserRouter, type RouteObject } from 'react-router';

import { MainMenu } from '../screens/menu/MainMenu';
import { MatchScreen } from '../screens/match/MatchScreen';
import { NotFound, RouteError } from '../screens/RouteError';
import { AppShell } from './AppShell';
import { LazyPreview } from './LazyPreview';

/** Every address of the client. Matches are addressed by id only; a token is never in a URL. */
export const routes: RouteObject[] = [
  {
    path: '/',
    element: <AppShell />,
    errorElement: <RouteError />,
    children: [
      { index: true, element: <MainMenu /> },
      { path: 'match/:matchId', element: <MatchScreen /> },
      { path: '*', element: <NotFound /> },
    ],
  },
  { path: '/preview/*', element: <LazyPreview /> },
];

export function createRouter() {
  return createBrowserRouter(routes);
}
