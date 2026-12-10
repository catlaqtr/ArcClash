import { screen, waitFor, within } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { beforeEach, describe, expect, it } from 'vitest';

import type { MatchView, SynergyInfo } from '../../api/schemas';
import type { Services } from '../../app/services';
import { contentHandler, renderApp, testServices } from '../../test/renderApp';
import { duelView, MATCH_ID, realMagic, ScriptedMatch } from '../../test/scripted';
import { server } from '../../test/server';

let services: Services;

beforeEach(() => {
  services = testServices();
  server.use(contentHandler);
});

const STANCES = ['ATTACK', 'DEFENSE', 'SPEED'] as const;

const tier: SynergyInfo = {
  id: 'lab-ninja-ii',
  name: 'Ninja II',
  kind: 'ROSTER_SYNERGY',
  structure: 'FACTION_TIER',
  factions: ['Ninja'],
  tier: 'II',
  beneficiary: null,
  rulesText: 'Your Ninja fighter gets +2 Speed.',
};
const pair: SynergyInfo = {
  id: 'lab-pair-np',
  name: 'Ninja → Pirate',
  kind: 'BATTLE_ORDER_SYNERGY',
  structure: 'PAIR',
  factions: ['Ninja', 'Pirate'],
  tier: null,
  beneficiary: null,
  rulesText: 'Your Pirate fighter gets +1 Attack.',
};
const chain: SynergyInfo = {
  ...pair,
  id: 'lab-chain-npk',
  name: 'Ninja → Pirate → Knight',
  structure: 'CHAIN',
  factions: ['Ninja', 'Pirate', 'Knight'],
  rulesText: 'Your Knight fighter gets +3 Defense.',
};

/** A contract-v3 development match awaiting the first duel submission. */
function v3View(): MatchView {
  const base = duelView();
  const fighters = base.roster.map((r) => r.character.id);
  return {
    ...base,
    contract: 'V3',
    development: true,
    rulesetVersion: 'dev-e4-lab',
    rulesetHash: 'a'.repeat(64),
    yourSynergies: null,
    magic: {
      deck: [],
      selected: [
        { card: { ...realMagic('spell-shield'), faction: 'Ninja' }, used: false },
        { card: realMagic('flame-blade'), used: false },
      ],
    },
    synergyPreview: {
      factions: [
        { faction: 'Ninja', count: 2, activeTier: 'II', nextTierAt: 3, activeSynergy: tier },
        { faction: 'Pirate', count: 1, activeTier: null, nextTierAt: 2, activeSynergy: null },
      ],
      rosterSynergies: [tier],
      partnerships: [],
      previousFactions: [],
      nextDuel: [
        {
          characterId: 'ninja_mist_runner',
          tier,
          partnership: null,
          battleOrder: null,
          replacedPair: null,
        },
      ],
      battleOrder: [
        { synergy: pair, matched: 0, replacesPair: null },
        { synergy: chain, matched: 0, replacesPair: pair },
      ],
    },
    magicChecks: fighters.flatMap((characterId) =>
      STANCES.flatMap((stance) => [
        {
          magicId: 'spell-shield',
          characterId,
          stance,
          refusal: characterId.startsWith('ninja') ? null : 'magic-faction-mismatch',
        },
        {
          magicId: 'flame-blade',
          characterId,
          stance,
          refusal:
            characterId === 'ninja_mist_runner' && stance === 'SPEED'
              ? 'magic-suppressed-by-event'
              : null,
        },
      ]),
    ),
  };
}

describe('contract-v3 duel board', () => {
  it('marks the development match and shows the own synergy preview', async () => {
    const match = new ScriptedMatch(v3View(), (_c, current) => current);
    match.install(services);
    server.use(...match.handlers());
    renderApp(`/match/${MATCH_ID}`, services);

    expect(await screen.findByTestId('development-badge')).toHaveTextContent(
      /Development match · ruleset dev-e4-lab .* not counted in any statistics/,
    );
    const panel = screen.getByRole('region', { name: 'Your synergies' });
    expect(
      within(panel).getByText(/Ninja · 2 drafted · tier II active · next tier at 3/),
    ).toBeInTheDocument();
    expect(within(panel).getByText(/replaces Ninja → Pirate/)).toBeInTheDocument();
    expect(within(panel).getByText('Mist Runner')).toBeInTheDocument();
    // the chosen fighter's selected synergy appears as a chip under the card
    const team = screen.getByRole('region', { name: 'Your team' });
    expect(within(team).getAllByText('Ninja II').length).toBeGreaterThan(0);
  });

  it('refuses magic the server would refuse, with the reason, and sends only allowed choices', async () => {
    const match = new ScriptedMatch(v3View(), (_c, current) => ({
      ...current,
      version: current.version + 1,
    }));
    match.install(services);
    server.use(...match.handlers());
    renderApp(`/match/${MATCH_ID}`, services);

    await screen.findByRole('heading', { level: 1, name: 'Battlefield: set 1, duel 1' });
    const team = screen.getByRole('region', { name: 'Your team' });
    const lockIn = screen.getByRole('button', { name: 'Lock in' });

    // A Knight cannot use the Ninja-only card: it is not selectable and says why.
    await userEvent.click(within(team).getByRole('button', { name: /Sun Lancer/ }));
    expect(
      screen.getByText('Spell Shield can only be used by a Ninja fighter.'),
    ).toBeInTheDocument();
    expect(screen.queryByRole('button', { name: /Spell Shield/ })).toBeNull();

    // The event would certainly suppress Flame Blade for Mist Runner in Speed.
    await userEvent.click(within(team).getByRole('button', { name: /Mist Runner/ }));
    await userEvent.click(screen.getByRole('button', { name: /Flame Blade/ }));
    await userEvent.click(screen.getByRole('radio', { name: /^Speed/ }));
    expect(screen.getByRole('alert')).toHaveTextContent(
      'Heavy Fog would suppress Flame Blade with this fighter and stance.',
    );
    expect(lockIn).toBeDisabled();

    await userEvent.click(screen.getByRole('radio', { name: /^Attack/ }));
    expect(screen.queryByText(/would suppress Flame Blade/)).toBeNull();
    expect(lockIn).toBeEnabled();
    await userEvent.click(lockIn);
    await waitFor(() => {
      expect(match.commands[0]?.body).toEqual({
        setNumber: 1,
        duelNumber: 1,
        characterId: 'ninja_mist_runner',
        stance: 'ATTACK',
        magicId: 'flame-blade',
      });
    });
  });
});
