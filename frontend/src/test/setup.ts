import '@testing-library/jest-dom/vitest';

import { cleanup } from '@testing-library/react';
import { afterAll, afterEach, beforeAll } from 'vitest';

import { server } from './server';

// Captured once: a test may stub the global with a broken storage.
const realLocalStorage = window.localStorage;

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
