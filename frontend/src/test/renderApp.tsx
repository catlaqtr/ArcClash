import { render } from '@testing-library/react';
import { http, HttpResponse } from 'msw';
import { createMemoryRouter, RouterProvider } from 'react-router';

import { createApiClient } from '../api/client';
import { failureAction } from '../api/problems';
import { routes } from '../app/router';
import { createQueryClient, createServices, type Services } from '../app/services';
import { ServicesProvider } from '../app/ServicesProvider';
import contentJson from '../preview/fixtures/content-prototype-2.json';
import { createCommandRunner } from '../match/commands';
import { PresentationProvider } from '../settings/PresentationProvider';
import { memoryStore } from '../session/storage';

/** Services for component tests: memory storage, no tab lock, fast and few retries. */
export function testServices(): Services {
  const queryClient = createQueryClient();
  queryClient.setDefaultOptions({
    queries: {
      ...queryClient.getDefaultOptions().queries,
      // One quick retry of a transient failure, as in the app but without the waiting.
      retry: (count, error) => count < 1 && failureAction(error) === 'retry',
      retryDelay: 1,
      refetchOnWindowFocus: false,
    },
  });
  const services = createServices({
    api: createApiClient({ baseUrl: 'http://localhost' }),
    store: memoryStore(),
    locks: (_name, task) => task(),
    queryClient,
  });
  // Commands retry transient failures without waiting.
  const commands = createCommandRunner({
    api: services.api,
    token: (id) => services.credentials.token(id),
    onView: services.acceptView,
    sleep: () => Promise.resolve(),
    backoffMs: [1, 1],
  });
  return {
    ...services,
    commands,
    creation: { ...services.creation, sleep: () => Promise.resolve(), backoffMs: [1, 1] },
  };
}

/** The public content endpoint, answered from the committed prototype-2 snapshot. */
export const contentHandler = http.get('*/api/content/current', () =>
  HttpResponse.json(contentJson),
);

/** Mounts the real routes at `path` in a memory router. */
export function renderApp(path: string, services: Services) {
  const router = createMemoryRouter(routes, { initialEntries: [path] });
  const result = render(
    <ServicesProvider services={services}>
      <PresentationProvider>
        <RouterProvider router={router} />
      </PresentationProvider>
    </ServicesProvider>,
  );
  return { ...result, router };
}
