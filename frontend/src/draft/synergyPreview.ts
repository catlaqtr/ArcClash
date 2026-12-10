import type { SynergyInfo, SynergyPreview } from '../api/schemas';

/** The selected synergies of one of your remaining fighters, for chips under the card. */
export function nextDuelSynergies(preview: SynergyPreview | null | undefined, characterId: string) {
  const entry = preview?.nextDuel.find((f) => f.characterId === characterId);
  if (entry === undefined) {
    return [];
  }
  return [entry.tier, entry.partnership, entry.battleOrder]
    .filter((s): s is SynergyInfo => s != null)
    .map((s) => ({ id: s.id, name: s.name, text: s.rulesText, type: s.kind }));
}
