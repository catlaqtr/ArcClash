import { memo } from 'react';

import { TONE_COLORS, type MagicTone } from './magicTone';
import { seededRng } from './prng';
import { useSvgId } from './useSvgId';

/** Procedural rune art for a magic card, seeded by the card id. Original placeholder art. */
export const MagicSigil = memo(function MagicSigil({
  seed,
  tone,
  className,
}: {
  seed: string;
  tone: MagicTone;
  className?: string;
}) {
  const id = useSvgId('mg');
  const rng = seededRng(`${seed}:sigil`);
  const c = TONE_COLORS[tone];
  const ticks = 10 + rng.int(8);
  const rotate = rng.range(0, 360);

  return (
    <svg
      viewBox="0 0 100 100"
      preserveAspectRatio="xMidYMid slice"
      className={className}
      aria-hidden="true"
      focusable="false"
    >
      <defs>
        <radialGradient id={`${id}-bg`} cx="0.5" cy="0.45" r="0.75">
          <stop offset="0" stopColor={c.b} stopOpacity="0.9" />
          <stop offset="0.6" stopColor="#100c1e" />
          <stop offset="1" stopColor="#05040a" />
        </radialGradient>
        <radialGradient id={`${id}-core`} cx="0.5" cy="0.5" r="0.5">
          <stop offset="0" stopColor={c.glow} stopOpacity="0.95" />
          <stop offset="1" stopColor={c.a} stopOpacity="0" />
        </radialGradient>
      </defs>
      <rect width="100" height="100" fill={`url(#${id}-bg)`} />
      <g
        transform={`rotate(${rotate.toFixed(1)} 50 50)`}
        fill="none"
        stroke={c.a}
        strokeLinecap="round"
      >
        <circle cx="50" cy="50" r="36" strokeWidth="1.2" opacity="0.8" />
        <circle cx="50" cy="50" r="30" strokeWidth="0.6" strokeDasharray="2 2.6" opacity="0.7" />
        {Array.from({ length: ticks }, (_, i) => {
          const len = rng.range(2.5, 6.5);
          return (
            <path
              key={i}
              transform={`rotate(${((360 / ticks) * i).toFixed(2)} 50 50)`}
              d={`M50 ${(10 - len / 2).toFixed(2)}v${len.toFixed(2)}`}
              strokeWidth="1.1"
            />
          );
        })}
        <circle cx="50" cy="50" r="21" strokeWidth="0.8" opacity="0.6" />
      </g>
      <circle cx="50" cy="50" r="24" fill={`url(#${id}-core)`} opacity="0.55" />
      <g fill={c.glow} stroke="#0b0716" strokeWidth="0.8" strokeLinejoin="round">
        <ToneGlyph tone={tone} />
      </g>
    </svg>
  );
});

function ToneGlyph({ tone }: { tone: MagicTone }) {
  switch (tone) {
    case 'boon':
      return (
        <>
          <path d="M50 30 l12 13 h-7 v8 h-10 v-8 h-7Z" />
          <path d="M38 58 l12 -9 l12 9 v6 l-12 -9 l-12 9Z" />
        </>
      );
    case 'hex':
      return (
        <>
          <path d="M50 70 l-12 -13 h7 v-8 h10 v8 h7Z" />
          <path d="M37 34 q13 10 26 0 l-4 10 q-9 5 -18 0Z" />
        </>
      );
    case 'ward':
      return <path d="M50 30 l16 8 v12 c0 10 -7 16 -16 20 c-9 -4 -16 -10 -16 -20 v-12Z" />;
    case 'warp':
      return (
        <>
          <path d="M34 42 h24 v-6 l10 9 l-10 9 v-6 h-24Z" />
          <path d="M66 62 h-24 v6 l-10 -9 l10 -9 v6 h24Z" opacity="0.85" />
        </>
      );
  }
}
