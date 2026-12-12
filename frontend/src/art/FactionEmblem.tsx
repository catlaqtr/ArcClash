import { useSvgId } from './useSvgId';

import { factionStyle } from './factions';

interface EmblemProps {
  readonly faction: string;
  readonly size?: number | string;
  /** Accessible name; omit when a visible label is next to the emblem. */
  readonly title?: string;
  readonly className?: string;
}

/**
 * Original faction emblems (placeholder art, no third-party marks or religious symbols):
 * Ninja crescent and shuriken, Pirate compass wheel, Knight shield and sword, Mage rune circle and
 * crystal; for the development content's expansion factions, Samurai blade before a sun, Demon
 * horns over a flame, Undead skull under a pale crescent, Beast claw marks; Celestial radiant ring,
 * Mech gear with a glowing core, Dragon horned eye with a slit pupil, Spirit three circling wisps.
 */
export function FactionEmblem({ faction, size = 48, title, className }: EmblemProps) {
  const id = useSvgId('em');
  const style = factionStyle(faction);
  const { primary, secondary, glow, deep } = style.colors;
  const metal = `${id}-metal`;
  const glowId = `${id}-glow`;

  return (
    <svg
      viewBox="0 0 64 64"
      width={size}
      height={size}
      className={className}
      role={title === undefined ? undefined : 'img'}
      aria-hidden={title === undefined ? true : undefined}
      focusable="false"
    >
      {title !== undefined && <title>{title}</title>}
      <defs>
        <linearGradient id={metal} x1="0" y1="0" x2="0" y2="1">
          <stop offset="0" stopColor={glow} />
          <stop offset="0.55" stopColor={primary} />
          <stop offset="1" stopColor={secondary} />
        </linearGradient>
        <radialGradient id={glowId} cx="0.5" cy="0.5" r="0.5">
          <stop offset="0" stopColor={primary} stopOpacity="0.55" />
          <stop offset="1" stopColor={primary} stopOpacity="0" />
        </radialGradient>
      </defs>
      <circle cx="32" cy="32" r="31" fill={`url(#${glowId})`} />
      <Glyph faction={style.key} fill={`url(#${metal})`} deep={deep} glow={glow} />
    </svg>
  );
}

function Glyph({
  faction,
  fill,
  deep,
  glow,
}: {
  faction: string;
  fill: string;
  deep: string;
  glow: string;
}) {
  const stroke = { stroke: deep, strokeWidth: 1.4, strokeLinejoin: 'round' as const };
  switch (faction) {
    case 'Ninja':
      return (
        <g>
          <path d="M34 7a24 24 0 1 0 22 33A19 19 0 1 1 34 7Z" fill={fill} {...stroke} />
          <path
            d="M43 27l3.2 10.6L57 41l-10.8 3.4L43 55l-3.2-10.6L29 41l10.8-3.4Z"
            fill={glow}
            {...stroke}
          />
          <circle cx="43" cy="41" r="2.6" fill={deep} />
        </g>
      );
    case 'Pirate':
      return (
        <g>
          {Array.from({ length: 8 }, (_, i) => (
            <g key={i} transform={`rotate(${i * 45} 32 32)`}>
              <rect x="30.4" y="4" width="3.2" height="14" rx="1.2" fill={fill} {...stroke} />
              <circle cx="32" cy="5.5" r="3.4" fill={fill} {...stroke} />
            </g>
          ))}
          <circle cx="32" cy="32" r="15" fill="none" stroke={fill} strokeWidth="5" />
          <circle cx="32" cy="32" r="15" fill="none" stroke={deep} strokeWidth="1" />
          <path
            d="M32 19l3.4 9.6L45 32l-9.6 3.4L32 45l-3.4-9.6L19 32l9.6-3.4Z"
            fill={glow}
            {...stroke}
          />
        </g>
      );
    case 'Knight':
      return (
        <g>
          <path
            d="M32 5 54 11v18c0 15-9.5 25-22 30C19.5 54 10 44 10 29V11Z"
            fill={fill}
            {...stroke}
          />
          <path d="M32 9.5 50 14.4V29c0 12.4-7.6 20.7-18 25.2Z" fill={deep} opacity="0.28" />
          <path d="M30.2 15h3.6v26h-3.6z" fill={glow} {...stroke} />
          <path d="M23 39h18v3.6H23z" fill={glow} {...stroke} />
          <path d="M30.6 42.6h2.8V49h-2.8z" fill={deep} />
          <circle cx="32" cy="50.6" r="2.4" fill={glow} {...stroke} />
        </g>
      );
    case 'Mage':
      return (
        <g>
          <circle cx="32" cy="32" r="25" fill="none" stroke={fill} strokeWidth="2.6" />
          <circle
            cx="32"
            cy="32"
            r="19.5"
            fill="none"
            stroke={fill}
            strokeWidth="1.2"
            strokeDasharray="3 2.4"
          />
          {Array.from({ length: 6 }, (_, i) => (
            <path
              key={i}
              transform={`rotate(${i * 60} 32 32)`}
              d="M32 4.5l2.2 3.6-2.2 3.6-2.2-3.6Z"
              fill={glow}
            />
          ))}
          <path d="M32 11 41 27 32 53 23 27Z" fill={fill} {...stroke} />
          <path d="M32 11v42M23 27h18" stroke={deep} strokeWidth="1" opacity="0.6" />
          <path d="M32 11 41 27H32Z" fill={glow} opacity="0.55" />
        </g>
      );
    case 'Samurai':
      return (
        <g>
          <circle cx="32" cy="32" r="17" fill={fill} {...stroke} />
          <path d="M12 52 49 15l3.2 3.2L15.2 55.2Z" fill={glow} {...stroke} />
          <path d="M16.4 40.8l6.8 6.8-3.2 3.2-6.8-6.8Z" fill={deep} />
          <ellipse
            cx="21.6"
            cy="42.4"
            rx="6"
            ry="2.4"
            transform="rotate(-45 21.6 42.4)"
            fill={glow}
            {...stroke}
          />
        </g>
      );
    case 'Demon':
      return (
        <g>
          <path d="M14 10c-4 12 0 22 12 24-6-6-8-14-12-24Z" fill={fill} {...stroke} />
          <path d="M50 10c4 12 0 22-12 24 6-6 8-14 12-24Z" fill={fill} {...stroke} />
          <path
            d="M32 20c8 9 12 15 12 22a12 12 0 0 1-24 0c0-5 3-9 6-12 0 5 2 8 5 9-2-7 0-13 1-19Z"
            fill={glow}
            {...stroke}
          />
          <path d="M32 40c3 3 4 5 4 7a4 4 0 0 1-8 0c0-2 2-4 4-7Z" fill={deep} />
        </g>
      );
    case 'Undead':
      return (
        <g>
          <path d="M41 6a15 15 0 1 0 10 23A12 12 0 1 1 41 6Z" fill={glow} opacity="0.7" />
          <path
            d="M32 16c-10 0-17 7-17 16 0 6 3 10 7 12v7h20v-7c4-2 7-6 7-12 0-9-7-16-17-16Z"
            fill={fill}
            {...stroke}
          />
          <circle cx="25.5" cy="33" r="4.2" fill={deep} />
          <circle cx="38.5" cy="33" r="4.2" fill={deep} />
          <path d="M32 38l-2.4 4.4h4.8Z" fill={deep} />
          <path d="M27 51v-5M32 51v-5M37 51v-5" stroke={deep} strokeWidth="1.4" />
        </g>
      );
    case 'Beast':
      return (
        <g>
          {[-11, 0, 11].map((dx) => (
            <path
              key={dx}
              transform={`translate(${String(dx)} 0)`}
              d="M27 8c4 10 7 22 6 48-3-12-7-24-10-34-1-5 1-10 4-14Z"
              fill={dx === 0 ? glow : fill}
              {...stroke}
            />
          ))}
        </g>
      );
    case 'Celestial':
      return (
        <g>
          {Array.from({ length: 8 }, (_, i) => (
            <path
              key={i}
              transform={`rotate(${String(i * 45 + 22.5)} 32 32)`}
              d="M32 4l3.2 12h-6.4Z"
              fill={glow}
              {...stroke}
            />
          ))}
          <circle cx="32" cy="32" r="15" fill="none" stroke={fill} strokeWidth="6" />
          <circle cx="32" cy="32" r="15" fill="none" stroke={deep} strokeWidth="1" />
          <path
            d="M32 24l2.4 5.6L40 32l-5.6 2.4L32 40l-2.4-5.6L24 32l5.6-2.4Z"
            fill={glow}
            {...stroke}
          />
        </g>
      );
    case 'Mech':
      return (
        <g>
          {Array.from({ length: 8 }, (_, i) => (
            <rect
              key={i}
              transform={`rotate(${String(i * 45)} 32 32)`}
              x="27.5"
              y="5"
              width="9"
              height="10"
              rx="1.5"
              fill={fill}
              {...stroke}
            />
          ))}
          <circle cx="32" cy="32" r="19" fill={fill} {...stroke} />
          <circle cx="32" cy="32" r="9" fill={deep} />
          <circle cx="32" cy="32" r="5" fill={glow} />
        </g>
      );
    case 'Dragon':
      return (
        <g>
          <path d="M14 26C10 16 12 9 18 5c-1 7 1 13 6 17Z" fill={fill} {...stroke} />
          <path d="M50 26c4-10 2-17-4-21 1 7-1 13-6 17Z" fill={fill} {...stroke} />
          <path
            d="M6 38c8-12 18-16 26-16s18 4 26 16c-8 12-18 16-26 16S14 50 6 38Z"
            fill={fill}
            {...stroke}
          />
          <ellipse cx="32" cy="38" rx="11" ry="11" fill={glow} {...stroke} />
          <path d="M32 28c-3 4-3 16 0 20 3-4 3-16 0-20Z" fill={deep} />
        </g>
      );
    case 'Spirit':
      return (
        <g>
          {[0, 120, 240].map((angle) => (
            <path
              key={angle}
              transform={`rotate(${String(angle)} 32 32)`}
              d="M32 8c9 3 13 11 9 18-3 5-9 6-13 3 5 0 8-3 8-7 0-5-2-9-4-14Z"
              fill={angle === 0 ? glow : fill}
              {...stroke}
            />
          ))}
          <circle cx="32" cy="32" r="5" fill={glow} {...stroke} />
        </g>
      );
    default:
      return <circle cx="32" cy="32" r="16" fill={fill} {...stroke} />;
  }
}
