import { createBrowserRouter, type RouteObject } from 'react-router';

import { ArenaHomeScreen } from '../screens/arena/ArenaHomeScreen';
import { ArenaRunScreen } from '../screens/arena/ArenaRunScreen';
import { DeckScreen } from '../screens/deck/DeckScreen';
import { DuelLabScreen } from '../screens/practice/DuelLabScreen';
import { HistoryScreen } from '../screens/history/HistoryScreen';
import { MainMenu } from '../screens/menu/MainMenu';
import { MatchScreen } from '../screens/match/MatchScreen';
import { NotFound, RouteError } from '../screens/RouteError';
import { SettingsScreen } from '../screens/settings/SettingsScreen';
import { AppShell } from './AppShell';
import { LazyCollection, LazyDeckEditor, LazyDecks } from './LazyDecks';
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
      { path: 'match/:matchId/duels/:setNumber/:duelNumber', element: <MatchScreen /> },
      { path: 'deck', element: <DeckScreen /> },
      { path: 'decks', element: <LazyDecks /> },
      { path: 'decks/:deckId', element: <LazyDeckEditor /> },
      { path: 'collection', element: <LazyCollection /> },
      { path: 'history', element: <HistoryScreen /> },
      { path: 'settings', element: <SettingsScreen /> },
      { path: 'practice/duel-lab', element: <DuelLabScreen /> },
      { path: 'arena', element: <ArenaHomeScreen /> },
      { path: 'arena/:runId', element: <ArenaRunScreen /> },
      { path: '*', element: <NotFound /> },
    ],
  },
  { path: '/preview/*', element: <LazyPreview /> },
];

export function createRouter() {
  return createBrowserRouter(routes);
}
