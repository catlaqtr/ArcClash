import '@testing-library/jest-dom/vitest';

import { cleanup } from '@testing-library/react';
import { afterAll, afterEach, beforeAll } from 'vitest';

import { server } from './server';

// Captured once: a test may stub the global with a broken storage.
const realLocalStorage = window.localStorage;

// jsdom has no matchMedia; the presentation settings read prefers-reduced-motion through it.
if (typeof window.matchMedia !== 'function') {
  Object.defineProperty(window, 'matchMedia', {
    configurable: true,
    value: (query: string): MediaQueryList =>
      ({
        matches: false,
        media: query,
        onchange: null,
        addEventListener: () => undefined,
        removeEventListener: () => undefined,
        dispatchEvent: () => false,
      }) as unknown as MediaQueryList,
  });
}

// jsdom does not implement scrolling; screens scroll to the top when they change.
Object.defineProperty(window, 'scrollTo', { configurable: true, value: () => undefined });

beforeAll(() => {
  server.listen({ onUnhandledFrame: 'error' });
});

afterEach(() => {
  cleanup();
  server.resetHandlers();
  realLocalStorage.clear();
});

afterAll(() => {
  server.close();
});
