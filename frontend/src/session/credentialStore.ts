import { z } from 'zod';

import { PREFIX, readJson, type KeyValueStore } from './storage';

const TOKEN = `${PREFIX}token.`;
const CANDIDATE = `${PREFIX}candidate.`;

const TokenRecord = z.object({ token: z.string().min(1), savedAt: z.number() });

export interface Candidate {
  readonly attemptId: string;
  readonly token: string;
  readonly savedAt: number;
}

/**
 * Participant tokens per match (B2, local development only). A token is sent only in the
 * Authorization header; it is never part of a route, URL, log or error.
 *
 * Tokens from creation responses are first stored as <em>candidates</em>, one storage key per
 * attempt, so concurrent attempts in several tabs can never overwrite each other's token: whatever
 * the timing, every issued token is kept until one of them is confirmed by a successful request.
 * Confirmation keeps that token and discards the others.
 */
export class CredentialStore {
  private readonly store: KeyValueStore;
  private readonly now: () => number;

  constructor(store: KeyValueStore, now: () => number = Date.now) {
    this.store = store;
    this.now = now;
  }

  /** The confirmed token, if any. */
  token(matchId: string): string | null {
    const record = TokenRecord.safeParse(readJson(this.store, TOKEN + matchId));
    return record.success ? record.data.token : null;
  }

  saveCandidate(matchId: string, attemptId: string, token: string): void {
    this.store.setItem(
      `${CANDIDATE}${matchId}.${attemptId}`,
      JSON.stringify({ token, savedAt: this.now() }),
    );
  }

  /** Unconfirmed tokens for a match, newest first. */
  candidates(matchId: string): Candidate[] {
    const prefix = `${CANDIDATE}${matchId}.`;
    const result: Candidate[] = [];
    for (const key of this.store.keys()) {
      if (!key.startsWith(prefix)) {
        continue;
      }
      const record = TokenRecord.safeParse(readJson(this.store, key));
      if (record.success) {
        result.push({ attemptId: key.slice(prefix.length), ...record.data });
      } else {
        this.store.removeItem(key);
      }
    }
    return result.sort((a, b) => b.savedAt - a.savedAt);
  }

  /** Every token worth trying for a match: the confirmed one first, then candidates, newest first. */
  tokensToTry(matchId: string): string[] {
    const tokens: string[] = [];
    const confirmed = this.token(matchId);
    if (confirmed !== null) {
      tokens.push(confirmed);
    }
    for (const candidate of this.candidates(matchId)) {
      if (!tokens.includes(candidate.token)) {
        tokens.push(candidate.token);
      }
    }
    return tokens;
  }

  /** The server accepted this token: keep it as the match's token and drop the candidates. */
  confirm(matchId: string, token: string): void {
    this.store.setItem(TOKEN + matchId, JSON.stringify({ token, savedAt: this.now() }));
    for (const candidate of this.candidates(matchId)) {
      this.store.removeItem(`${CANDIDATE}${matchId}.${candidate.attemptId}`);
    }
  }

  forget(matchId: string): void {
    this.store.removeItem(TOKEN + matchId);
    for (const candidate of this.candidates(matchId)) {
      this.store.removeItem(`${CANDIDATE}${matchId}.${candidate.attemptId}`);
    }
  }
}
