import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { useCallback, useState } from 'react';
import { useNavigate } from 'react-router';

import type { ArenaCommand } from '../api/client';
import type { ArenaView } from '../api/arenaSchemas';
import { ApiError } from '../api/errors';
import { failureAction } from '../api/problems';
import { useServices } from '../app/servicesContext';
import { ArenaError, openEncounter, runToken, startArenaRun } from '../session/arenaSession';

export const arenaQueryKey = (runId: string) => ['arena-run', runId] as const;

/** Keeps the newer of two views of a run (views carry an increasing version). */
function newer(current: ArenaView | undefined, next: ArenaView): ArenaView {
  return current !== undefined && current.version > next.version ? current : next;
}

/** The server's view of a run, with this browser's token; `null` data when it holds no token. */
export function useArenaRun(runId: string | undefined) {
  const services = useServices();
  return useQuery<ArenaView | null>({
    queryKey: arenaQueryKey(runId ?? ''),
    queryFn: async () => {
      if (runId === undefined || services.api.getArenaRun === undefined) {
        return null;
      }
      const token = runToken(services.arena, runId);
      if (token === null) {
        return null;
      }
      const view = await services.api.getArenaRun(runId, token);
      services.runs.record(view);
      return view;
    },
    enabled: runId !== undefined,
  });
}

/** Sends a run command; the answer (the run's new view) replaces the cached one. */
export function useArenaCommand(runId: string) {
  const services = useServices();
  const queryClient = useQueryClient();
  return useMutation<ArenaView, unknown, ArenaCommand>({
    mutationFn: async (command) => {
      const token = runToken(services.arena, runId);
      if (token === null || services.api.sendArenaCommand === undefined) {
        throw new ArenaError('This browser does not hold the key for this run.');
      }
      return services.api.sendArenaCommand(runId, token, command);
    },
    onSuccess: (view) => {
      services.runs.record(view);
      queryClient.setQueryData<ArenaView | null>(arenaQueryKey(runId), (current) =>
        newer(current ?? undefined, view),
      );
    },
    onError: (error) => {
      // A stale or finished picture: load the run as the server has it now.
      const action = failureAction(error);
      if (action === 'refetch' || action === 'finished' || action === 'rule-violation') {
        void queryClient.invalidateQueries({ queryKey: arenaQueryKey(runId) });
      }
    },
  });
}

/** A client-safe sentence for a failed arena request. */
export function arenaErrorText(error: unknown): string {
  if (error instanceof ArenaError) {
    return error.message;
  }
  if (error instanceof ApiError && error.failure.kind === 'problem') {
    return error.failure.detail;
  }
  return failureAction(error) === 'retry'
    ? 'The server could not be reached. Try again.'
    : 'Something went wrong. Reload the run and try again.';
}

/** Starts a run and opens it. */
export function useStartArenaRun() {
  const services = useServices();
  const navigate = useNavigate();
  const queryClient = useQueryClient();
  const [starting, setStarting] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const start = useCallback(
    async (developmentPack: string) => {
      setStarting(true);
      setError(null);
      try {
        const view = await startArenaRun(services.arena, developmentPack);
        queryClient.setQueryData(arenaQueryKey(view.runId), view);
        await navigate(`/arena/${view.runId}`);
      } catch (failure) {
        setError(arenaErrorText(failure));
        setStarting(false);
      }
    },
    [services, navigate, queryClient],
  );
  return { starting, error, start };
}

/** Opens (or continues) an encounter of a run and goes to its match. */
export function useOpenEncounter() {
  const services = useServices();
  const navigate = useNavigate();
  const queryClient = useQueryClient();
  const [opening, setOpening] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const open = useCallback(
    async (run: ArenaView, encounterNumber: number) => {
      setOpening(true);
      setError(null);
      try {
        const opened = await openEncounter(services.arena, run, encounterNumber);
        if (opened.match !== null) {
          services.acceptView(opened.match);
        }
        if (opened.run !== null) {
          queryClient.setQueryData(arenaQueryKey(run.runId), opened.run);
        }
        await navigate(`/match/${opened.matchId}`);
      } catch (failure) {
        setError(arenaErrorText(failure));
        setOpening(false);
        void queryClient.invalidateQueries({ queryKey: arenaQueryKey(run.runId) });
      }
    },
    [services, navigate, queryClient],
  );
  return { opening, error, open };
}
