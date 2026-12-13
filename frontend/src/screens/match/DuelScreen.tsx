import { useState } from 'react';

import type { MatchView, PlayerSide } from '../../api/schemas';
import { useCounterBonus } from '../../app/useContent';
import { withArticle } from '../../art/factions';
import { useMagicLook } from '../../app/useMagicLook';
import { Battlefield, type DuelChoice } from '../../board/Battlefield';
import { Notice } from '../../components/Notice';
import { PlaqueButton } from '../../components/Plaque';
import { MAGIC_PICKS } from '../../draft/constants';
import { duelsOfCurrentSet } from '../../match/phase';
import { setScore } from '../../match/championship';
import { useMatchCommand } from '../../match/useMatchCommand';
import { DuelList } from './DuelList';
import { nextDuelSynergies } from '../../draft/synergyPreview';
import { SynergyPreviewPanel } from '../../draft/SynergyPreviewPanel';

const NO_CHOICE: DuelChoice = { fighter: null, stance: null, magic: null };

const seatOf = (side: PlayerSide, you: PlayerSide) => (side === you ? 'you' : 'opponent');

/**
 * `awaiting: YOUR_DUEL_SUBMISSION`: choose a fighter, a stance and optional magic in secret, then
 * lock in. The server resolves the duel at once (the CPU has already committed) and the answer is
 * the resolved duel, which the presentation queue reveals before anything else.
 */
export function DuelScreen({ view }: { view: MatchView }) {
  const command = useMatchCommand(view.matchId);
  const magicLook = useMagicLook();
  const counterBonus = useCounterBonus(view.rulesetVersion);
  const [choice, setChoice] = useState<DuelChoice>(NO_CHOICE);

  const duelNumber = view.duelNumber ?? duelsOfCurrentSet(view).length + 1;
  const setDuels = duelsOfCurrentSet(view);
  const last = setDuels.at(-1) ?? null;
  const opponentSide = view.opponent.seat;
  const opponentMagicUsed = setDuels.filter(
    (duel) => (opponentSide === 'PLAYER_ONE' ? duel.playerOne : duel.playerTwo).magic !== null,
  ).length;
  const opponentName = view.opponent.kind === 'CPU' ? 'CPU' : 'Opponent';

  const eventNote =
    last === null
      ? 'Drawn at random for the first duel of the set.'
      : last.winner === view.you
        ? `Chosen by the ${opponentName}, who lost duel ${last.duelNumber.toString()}.`
        : `Your choice after losing duel ${last.duelNumber.toString()}.`;

  // Contract v3: the server's own checks for this viewer's magic (faction, certain suppression).
  const refusalCode = (magicId: string): string | null => {
    if (choice.fighter === null) {
      return null;
    }
    const forFighter = (view.magicChecks ?? []).filter(
      (c) => c.magicId === magicId && c.characterId === choice.fighter,
    );
    if (choice.stance !== null) {
      return forFighter.find((c) => c.stance === choice.stance)?.refusal ?? null;
    }
    const codes = new Set(forFighter.map((c) => c.refusal));
    return codes.size === 1 ? ([...codes][0] ?? null) : null;
  };
  const refusalText = (magicId: string): string | null => {
    const code = refusalCode(magicId);
    const card = view.magic.selected.find((m) => m.card.id === magicId)?.card;
    const name = card?.name ?? 'This magic card';
    switch (code) {
      case null:
        return null;
      case 'magic-faction-mismatch':
        return `${name} can only be used by ${withArticle(card?.faction ?? 'matching')} fighter.`;
      case 'magic-suppressed-by-event':
        return `${view.activeEvent?.name ?? 'The battlefield event'} would suppress ${name} with this fighter and stance.`;
      default:
        return `${name} cannot be used with this choice.`;
    }
  };
  const magicRefused = choice.magic !== null && refusalCode(choice.magic) !== null;
  const ready = choice.fighter !== null && choice.stance !== null && !magicRefused;
  const fighterName = (id: string) =>
    view.roster.find((r) => r.character.id === id)?.character.name ?? id;
  const lockIn = () => {
    if (choice.fighter === null || choice.stance === null) {
      return;
    }
    void command.send({
      action: 'duel-submissions',
      body: {
        setNumber: view.setNumber,
        duelNumber,
        characterId: choice.fighter,
        stance: choice.stance,
        ...(choice.magic === null ? {} : { magicId: choice.magic }),
      },
    });
  };

  return (
    <Battlefield
      setNumber={view.setNumber}
      sets={setScore(view)}
      duelNumber={duelNumber}
      yourWins={view.score.yourDuelWins}
      opponentWins={view.score.opponentDuelWins}
      priority={view.priorityHolder === null ? null : seatOf(view.priorityHolder, view.you)}
      event={view.activeEvent}
      eventNote={eventNote}
      opponent={{
        name: opponentName,
        ready: view.opponent.ready,
        fightersRemaining: view.opponent.fightersRemaining,
        revealedFighters: view.opponent.revealedFighters,
        revealedMagic: view.opponent.revealedMagic,
        unrevealedMagic: Math.max(0, MAGIC_PICKS - opponentMagicUsed),
      }}
      roster={view.roster.map((entry) => ({ card: entry.character, played: entry.played }))}
      synergies={view.yourSynergies ?? null}
      magic={view.magic.selected}
      magicLook={magicLook}
      counterBonus={counterBonus}
      choice={choice}
      onChoice={setChoice}
      locked={command.busy}
      {...(view.contract === 'V3'
        ? {
            magicRefusal: refusalText,
            synergyPanel: (
              <SynergyPreviewPanel preview={view.synergyPreview} fighterName={fighterName} />
            ),
            fighterSynergies: (id: string) => nextDuelSynergies(view.synergyPreview, id),
          }
        : {})}
      actions={
        <>
          {command.message !== null && (
            <Notice tone={command.message.tone} onDismiss={command.clearMessage}>
              {command.message.text}
            </Notice>
          )}
          <PlaqueButton
            variant="primary"
            size="lg"
            disabled={!ready || command.busy}
            aria-busy={command.busy || undefined}
            onClick={lockIn}
          >
            {command.busy ? 'Revealing…' : 'Lock in'}
          </PlaqueButton>
        </>
      }
      footer={
        setDuels.length === 0 ? undefined : (
          <DuelList
            matchId={view.matchId}
            duels={setDuels}
            you={view.you}
            opponentName={opponentName}
            title={`Set ${view.setNumber.toString()} so far`}
          />
        )
      }
    />
  );
}
