import { useCallback, useState } from 'react';

import type { MatchCommand } from '../api/client';
import { useServices } from '../app/servicesContext';
import { CommandInFlightError, type CommandOutcome } from './commands';
import { matchQueryKey } from './viewOrdering';

export interface CommandMessage {
  readonly tone: 'info' | 'warning' | 'error';
  readonly text: string;
}

/** What the player is told after a command; `null` when the new view says it all. */
export function messageFor(outcome: CommandOutcome): CommandMessage | null {
  switch (outcome.kind) {
    case 'applied':
    case 'finished':
      return null;
    case 'refetched':
      return {
        tone: 'info',
        text: 'The match had already moved on (perhaps in another tab). This is the latest state.',
      };
    case 'rule-violation':
      return { tone: 'warning', text: outcome.detail };
    case 'lost-access':
      return { tone: 'error', text: 'This browser no longer has access to the match.' };
  }
}

export const UNREACHABLE: CommandMessage = {
  tone: 'error',
  text: 'The server could not be reached. Nothing was lost: try again when the connection is back.',
};

/**
 * Sends one gameplay command at a time for a match (the controls stay disabled while `busy`).
 * Transient failures are retried by the command runner; what remains is shown as a message.
 * The new view reaches the screen through the query cache, never through this hook.
 */
export function useMatchCommand(matchId: string) {
  const services = useServices();
  const [busy, setBusy] = useState(false);
  const [message, setMessage] = useState<CommandMessage | null>(null);

  const send = useCallback(
    async (command: MatchCommand): Promise<CommandOutcome | null> => {
      setBusy(true);
      setMessage(null);
      try {
        const outcome = await services.commands.run(matchId, command);
        setMessage(messageFor(outcome));
        if (outcome.kind === 'lost-access') {
          // The match screen re-reads the view and shows the lost-access state.
          void services.queryClient.invalidateQueries({ queryKey: matchQueryKey(matchId) });
        }
        return outcome;
      } catch (failure) {
        setMessage(
          failure instanceof CommandInFlightError
            ? { tone: 'info', text: failure.message }
            : UNREACHABLE,
        );
        return null;
      } finally {
        setBusy(false);
      }
    },
    [services, matchId],
  );

  const clearMessage = useCallback(() => {
    setMessage(null);
  }, []);

  return { busy, message, send, clearMessage };
}
