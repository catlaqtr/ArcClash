import { useState } from 'react';

import type { MatchView, PlayerSide } from '../../api/schemas';
import { useCounterBonus } from '../../app/useContent';
import { useMagicLook } from '../../app/useMagicLook';
import { Battlefield, type DuelChoice } from '../../board/Battlefield';
import { Notice } from '../../components/Notice';
import { PlaqueButton } from '../../components/Plaque';
import { MAGIC_PICKS } from '../../draft/constants';
import { duelsOfCurrentSet } from '../../match/phase';
import { useMatchCommand } from '../../match/useMatchCommand';
import { DuelList } from './DuelList';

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

  const ready = choice.fighter !== null && choice.stance !== null;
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
