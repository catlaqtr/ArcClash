/**
 * Creation idempotency keys (docs/api.md): 24 bytes from the browser's cryptographically secure
 * generator, base64url without padding: 32 characters, 192 bits. A key is a credential until the
 * returned token is first used, so it is stored only in the pending-creation record and never
 * logged. Math.random is never used for anything credential-related (enforced by lint).
 */
export const KEY_BYTES = 24;

export function randomBytes(length: number): Uint8Array {
  const bytes = new Uint8Array(length);
  globalThis.crypto.getRandomValues(bytes);
  return bytes;
}

export function base64Url(bytes: Uint8Array): string {
  let binary = '';
  for (const byte of bytes) {
    binary += String.fromCharCode(byte);
  }
  return btoa(binary).replaceAll('+', '-').replaceAll('/', '_').replace(/=+$/, '');
}

/** The server's format check: 32-128 characters of A-Z a-z 0-9 - _ with at least 8 distinct ones. */
export function isAcceptableKey(key: string): boolean {
  return /^[A-Za-z0-9_-]{32,128}$/.test(key) && new Set(key).size >= 8;
}

export function newIdempotencyKey(source: (length: number) => Uint8Array = randomBytes): string {
  // A 32-character random key has fewer than 8 distinct characters with negligible probability;
  // drawing again then keeps every key acceptable to the server.
  for (;;) {
    const key = base64Url(source(KEY_BYTES));
    if (isAcceptableKey(key)) {
      return key;
    }
  }
}

/** A random identifier for one creation attempt or browser tab. Not a credential. */
export function randomId(): string {
  return base64Url(randomBytes(12));
}
