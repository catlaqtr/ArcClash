import { mkdirSync } from 'node:fs';
import { join } from 'node:path';

import { devices, expect, test, type Page } from '@playwright/test';

/*
 * Captures the /preview checkpoint for visual review into screenshots/ (git-ignored): desktop at
 * 1440x900 and a phone at 390x844. The preview holds demonstration data only; no credentials exist
 * on these pages.
 */

const OUT = join(import.meta.dirname, '..', 'screenshots');
// The phone's size, scale and touch, in Chromium (the device entry defaults to WebKit).
const { defaultBrowserType: _webkit, ...PHONE } = devices['iPhone 13'];
mkdirSync(OUT, { recursive: true });

async function ready(page: Page, path: string) {
  await page.goto(path);
  await page.evaluate(() => document.fonts.ready);
  await expect(
    page
      .getByText(/Demonstration data|Demo data/)
      .filter({ visible: true })
      .first(),
  ).toBeVisible();
}

async function shot(page: Page, name: string) {
  await page.screenshot({ path: join(OUT, `${name}.png`) });
}

async function skipReplay(page: Page) {
  await page.getByRole('button', { name: 'Skip to the result' }).click();
  await page.waitForTimeout(900);
}

/** Shows the replay as it was right after the logged step (the log lists the steps shown). */
async function stepTo(page: Page, narration: string | RegExp) {
  const skip = page.getByRole('button', { name: 'Skip to the result' });
  if (await skip.isEnabled()) {
    await skip.click();
  }
  await page
    .getByRole('list', { name: 'Resolution steps' })
    .getByRole('button')
    .filter({ hasText: narration })
    .click();
  await showStage(page);
}

/** Scrolls the duel stage to just below the sticky top bar. */
async function showStage(page: Page) {
  await page.getByRole('region', { name: 'Duel 1 resolution' }).evaluate((el) => {
    window.scrollTo(0, el.getBoundingClientRect().top + window.scrollY - 76);
  });
  await page.waitForTimeout(900);
}

test.describe('desktop 1440x900', () => {
  test.use({ viewport: { width: 1440, height: 900 }, deviceScaleFactor: 2 });

  test('menu, cards and draft', async ({ page }) => {
    await ready(page, '/preview');
    await page.waitForTimeout(1600);
    await shot(page, '01-menu-desktop');

    await ready(page, '/preview/cards');
    await page.waitForTimeout(400);
    await shot(page, '02-cards-factions-desktop');
    await page.getByRole('heading', { name: 'Card states' }).scrollIntoViewIfNeeded();
    await page.evaluate(() => {
      window.scrollBy(0, -24);
    });
    await page.getByRole('button', { name: /Storm Caller/ }).click();
    await page.waitForTimeout(300);
    await shot(page, '03-cards-states-magic-desktop');
    await page.getByRole('heading', { name: /Hidden cards/ }).scrollIntoViewIfNeeded();
    await page.evaluate(() => {
      window.scrollBy(0, -24);
    });
    await shot(page, '04-cards-backs-events-desktop');

    await ready(page, '/preview/draft');
    await page.waitForTimeout(1200);
    await page.getByRole('button', { name: /Mist Runner/ }).click();
    await page.waitForTimeout(400);
    await shot(page, '05-draft-desktop');
  });

  test('battlefield', async ({ page }) => {
    await ready(page, '/preview/battlefield');
    await page.waitForTimeout(1500);
    await shot(page, '06-battlefield-event-announcement-desktop');
    await page.waitForTimeout(3000);
    await page.getByRole('button', { name: /Spell Shield/ }).click();
    await page.waitForTimeout(400);
    await shot(page, '07-battlefield-desktop');
    await page.getByRole('button', { name: 'Lock in' }).click();
    await expect(page.getByRole('link', { name: 'Reveal' })).toBeVisible();
    await page.waitForTimeout(400);
    await shot(page, '08-battlefield-locked-in-desktop');
  });

  test('duel resolution', async ({ page }) => {
    await ready(page, '/preview/duel');
    await page.waitForTimeout(2600);
    await shot(page, '09-duel-reveal-desktop');
    await stepTo(page, 'Spell Shield blocks Mirror Curse');
    await shot(page, '10-duel-spell-shield-blocks-desktop');
    await stepTo(page, /swaps ATK and DEF of Moon Veil/);
    await shot(page, '11-duel-stat-swap-desktop');
    await stepTo(page, /gains \+4 counter bonus/);
    await shot(page, '12-duel-counter-desktop');
    await skipReplay(page);
    await page.evaluate(() => {
      window.scrollTo(0, 0);
    });
    await shot(page, '13-duel-result-desktop');
    await showStage(page);
    await shot(page, '13b-duel-result-stage-desktop');
    await page.evaluate(() => {
      window.scrollTo(0, document.body.scrollHeight);
    });
    await page.waitForTimeout(300);
    await shot(page, '14-duel-log-desktop');

    await page.evaluate(() => {
      window.scrollTo(0, 0);
    });
    await page.getByRole('radio', { name: 'prototype-1' }).check();
    await page.getByRole('radio', { name: 'Player one' }).check();
    await skipReplay(page);
    await shot(page, '15-duel-prototype-1-result-desktop');
  });
});

test.describe('phone 390x844', () => {
  test.use(PHONE);

  test('all scenes', async ({ page }) => {
    await ready(page, '/preview');
    await page.waitForTimeout(1600);
    await shot(page, '21-menu-mobile');

    await ready(page, '/preview/draft');
    await page.waitForTimeout(1200);
    // Select through the comparison table; shows the offer, its navigation, the table and Confirm.
    await page
      .getByRole('table', { name: 'Compare all three' })
      .getByRole('button', { name: 'Sun Lancer' })
      .click();
    await page.getByRole('button', { name: 'Confirm pick' }).evaluate((el) => {
      el.scrollIntoView({ block: 'end' });
      window.scrollBy(0, 24);
    });
    await page.waitForTimeout(700);
    await shot(page, '22-draft-mobile');

    await ready(page, '/preview/battlefield');
    await page.waitForTimeout(4600);
    await page.evaluate(() => {
      window.scrollTo(0, 150);
    });
    await shot(page, '23-battlefield-top-mobile');
    await page.getByRole('heading', { name: 'Your team' }).scrollIntoViewIfNeeded();
    await page.evaluate(() => {
      window.scrollBy(0, -12);
    });
    await page.waitForTimeout(300);
    await shot(page, '24-battlefield-team-mobile');
    await page.getByRole('heading', { name: 'Stance' }).scrollIntoViewIfNeeded();
    await page.evaluate(() => {
      window.scrollBy(0, -12);
    });
    await page.waitForTimeout(300);
    await shot(page, '25-battlefield-choice-mobile');

    await ready(page, '/preview/duel');
    await skipReplay(page);
    await page.getByText('Victory').scrollIntoViewIfNeeded();
    await page.evaluate(() => {
      window.scrollBy(0, -260);
    });
    await page.waitForTimeout(300);
    await shot(page, '26-duel-result-mobile');
    await page.getByText('Duel power', { exact: false }).last().scrollIntoViewIfNeeded();
    await page.evaluate(() => {
      window.scrollBy(0, -340);
    });
    await page.waitForTimeout(300);
    await shot(page, '27-duel-your-fighter-mobile');
  });
});
