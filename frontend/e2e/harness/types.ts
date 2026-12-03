/** What the creation harness page exposes to Playwright. It never returns a token or a key. */
export interface HarnessState {
  readonly pending: boolean;
  readonly pendingHasMatch: boolean;
  readonly confirmedMatches: readonly string[];
  readonly candidateCount: number;
}

export type HarnessResult =
  { readonly ok: true; readonly matchId: string } | { readonly ok: false; readonly reason: string };

export interface Harness {
  readonly lockKind: 'web-locks' | 'lease';
  create(): Promise<HarnessResult>;
  resume(): Promise<HarnessResult | null>;
  state(): HarnessState;
  /** Loads the match with the stored token; true when the server accepts it. */
  verify(matchId: string): Promise<boolean>;
}

declare global {
  interface Window {
    arcclash?: Harness;
  }
}
