import { expect, type Page } from '@playwright/test';

/*
 * Plays a Quick Duel through the real screens. Every choice is the first legal one the screen
 * offers; the server decides everything else. Used by game.spec.ts.
 */

export const MATCH_URL = /\/match\/[0-9a-f-]{36}$/;

export async function startQuickDuel(page: Page): Promise<string> {
  await page.goto('/');
  await page.getByRole('button', { name: 'New Quick Duel' }).click();
  await page.waitForURL(MATCH_URL);
  return new URL(page.url()).pathname.split('/').pop()!;
}

const h1 = (page: Page) => page.getByRole('heading', { level: 1 });

export async function draftPick(page: Page, pick: number): Promise<void> {
  await expect(h1(page)).toHaveText(new RegExp(`Pick ${String(pick)}\\s*of 5`));
  const offered = page.getByRole('region', { name: 'Offered cards' });
  await offered.getByRole('button', { pressed: false }).first().click();
  await page.getByRole('button', { name: 'Confirm pick' }).click();
}

export async function draftTeam(page: Page): Promise<void> {
  for (let pick = 1; pick <= 5; pick++) {
    await draftPick(page, pick);
  }
}

export async function chooseMagic(page: Page): Promise<void> {
  await expect(h1(page)).toHaveText(/Choose 2 magic cards/);
  const deck = page.getByRole('region', { name: 'Your magic deck' });
  const cards = deck.getByRole('button');
  await cards.nth(0).click();
  await cards.nth(5).click();
  await page.getByRole('button', { name: 'Confirm magic' }).click();
}

export interface DuelOptions {
  /** Watch the reveal at the chosen speed instead of skipping it. */
  readonly watch?: boolean;
  /** Commit one of the selected magic cards if one is still unused. */
  readonly magic?: boolean;
}

/** Locks in the first unplayed fighter with a stance; returns the board's duel number. */
export async function lockIn(page: Page, stance: 'Attack' | 'Defense' | 'Speed', magic = false) {
  const heading = await h1(page).textContent();
  const duel = Number(/duel (\d+)/.exec(heading ?? '')?.[1]);
  // The announcement closes by itself; Escape closes it at once.
  await page.keyboard.press('Escape');
  const team = page.getByRole('region', { name: 'Your team' });
  await team.getByRole('button', { pressed: false }).first().click();
  await page.getByRole('radio', { name: new RegExp(`^${stance}`) }).click();
  if (magic) {
    const unused = page
      .getByRole('region', { name: /Your choice for duel/ })
      .getByRole('button', { pressed: false })
      // Lock in is in the same region; a refused magic card (contract v3) is not a button.
      .filter({ hasNotText: /^Lock in$/ });
    if ((await unused.count()) > 0) {
      await unused.first().click();
    }
  }
  await page.getByRole('button', { name: 'Lock in' }).click();
  return duel;
}

const CONTINUE =
  /^(Choose the next event|On to duel \d+|See the match result|See the set result|Next resolved duel|Draft the next set)$/;

/** Finishes the reveal on screen (watching or skipping) and continues; returns the label. */
export async function finishReveal(page: Page, watch = false): Promise<string> {
  await expect(h1(page)).toHaveText('Reveal');
  if (!watch) {
    await page.getByRole('button', { name: 'Skip to the result' }).click();
  }
  const next = page.getByRole('button', { name: CONTINUE });
  await expect(next).toBeVisible({ timeout: 45_000 });
  const label = (await next.textContent()) ?? '';
  await next.click();
  return label;
}

export async function chooseEvent(page: Page): Promise<void> {
  await expect(h1(page)).toHaveText('Choose the battlefield');
  const options = page.getByRole('region', { name: 'Offered events' });
  await options.getByRole('button').first().click();
  await page.getByRole('button', { name: 'Choose event' }).click();
}

const STANCES = ['Attack', 'Speed', 'Defense'] as const;

/** Plays duels until the result screen; returns the labels seen after each reveal. */
export async function playToTheEnd(page: Page, options: DuelOptions = {}): Promise<string[]> {
  const labels: string[] = [];
  for (let duel = 0; duel < 5; duel++) {
    await expect(h1(page)).toHaveText(/^Battlefield: set 1, duel \d+$/);
    await lockIn(page, STANCES[duel % 3]!, options.magic === true && duel < 2);
    const label = await finishReveal(page, options.watch === true && duel === 0);
    labels.push(label);
    if (label === 'See the match result') {
      return labels;
    }
    if (label === 'Choose the next event') {
      await chooseEvent(page);
    }
  }
  throw new Error(`no result after five duels: ${labels.join(', ')}`);
}

/**
 * E8: plays one set of a Championship from its draft to its last duel; returns whether the set
 * ended the match ('match') or another set follows ('set').
 */
export async function playSet(
  page: Page,
  setNumber: number,
  options: DuelOptions = {},
): Promise<'set' | 'match'> {
  await draftTeam(page);
  await chooseMagic(page);
  for (let duel = 0; duel < 5; duel++) {
    await expect(h1(page)).toHaveText(
      new RegExp(`^Battlefield: set ${String(setNumber)}, duel \\d+$`),
    );
    await lockIn(page, STANCES[(duel + setNumber) % 3]!, options.magic === true && duel < 2);
    const label = await finishReveal(page, false);
    if (label === 'See the match result') {
      return 'match';
    }
    if (label === 'See the set result') {
      return 'set';
    }
    if (label === 'Choose the next event') {
      await chooseEvent(page);
    }
  }
  throw new Error(`set ${String(setNumber)} did not end after five duels`);
}

/**
 * E8: plays a whole Championship through the real screens, calling `betweenSets` on each set
 * result screen before continuing to the next draft; returns the number of sets played.
 */
export async function playChampionship(
  page: Page,
  options: DuelOptions = {},
  betweenSets: (setNumber: number) => Promise<void> = async () => {},
): Promise<number> {
  for (let set = 1; set <= 3; set++) {
    const outcome = await playSet(page, set, options);
    if (outcome === 'match') {
      return set;
    }
    await expect(h1(page)).toHaveText(/^Set (won|lost)$/);
    await betweenSets(set);
    await page.getByRole('button', { name: `Draft set ${String(set + 1)}` }).click();
  }
  throw new Error('no Championship result after three sets');
}
