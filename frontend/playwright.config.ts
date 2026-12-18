import { defineConfig, devices } from '@playwright/test';

/**
 * - `fullstack`: real Chromium tabs against the Vite dev server and the real backend on :8081
 *   (start PostgreSQL and the backend first, see README): cross-tab creation and complete games.
 * - `preview`: the /preview checkpoint; needs no backend.
 * - `screenshots`: captures the preview at desktop and mobile sizes into screenshots/.
 */
export default defineConfig({
  testDir: './e2e',
  fullyParallel: false,
  workers: 1,
  reporter: [['list']],
  timeout: 60_000,
  use: { baseURL: 'http://localhost:5173', trace: 'off' },
  webServer: {
    command: 'npm run dev',
    url: 'http://localhost:5173',
    reuseExistingServer: true,
    timeout: 60_000,
  },
  projects: [
    {
      name: 'fullstack',
      testMatch:
        /(creation|game|development|decks|wave2|wave3|wave4|cpu|championship|arena)\.spec\.ts/,
      use: { ...devices['Desktop Chrome'] },
    },
    { name: 'preview', testMatch: /preview\.spec\.ts/, use: { ...devices['Desktop Chrome'] } },
    { name: 'screenshots', testMatch: /screenshots\.spec\.ts/ },
  ],
});
