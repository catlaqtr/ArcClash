import { memo } from 'react';

import { seededRng } from './prng';
import { useSvgId } from './useSvgId';

/** Procedural landscape art for the battlefield events. Unknown events get a neutral arena. */
export const EventArt = memo(function EventArt({
  eventId,
  className,
}: {
  eventId: string;
  className?: string;
}) {
  const id = useSvgId('ev');
  const rng = seededRng(`${eventId}:event`);
  const stars = Array.from({ length: 22 }, () => ({
    x: rng.range(0, 160),
    y: rng.range(0, 45),
    r: rng.range(0.2, 0.7),
  }));
  const scene = SCENES[eventId] ?? ARENA;
  return (
    <svg
      viewBox="0 0 160 100"
      preserveAspectRatio="xMidYMid slice"
      className={className}
      aria-hidden="true"
      focusable="false"
    >
      <defs>
        <linearGradient id={`${id}-sky`} x1="0" y1="0" x2="0" y2="1">
          <stop offset="0" stopColor={scene.sky[0]} />
          <stop offset="0.6" stopColor={scene.sky[1]} />
          <stop offset="1" stopColor={scene.sky[2]} />
        </linearGradient>
        <radialGradient id={`${id}-glow`} cx="0.5" cy="0.5" r="0.5">
          <stop offset="0" stopColor={scene.glow} stopOpacity="0.9" />
          <stop offset="1" stopColor={scene.glow} stopOpacity="0" />
        </radialGradient>
      </defs>
      <rect width="160" height="100" fill={`url(#${id}-sky)`} />
      <g fill="#fff" opacity="0.6">
        {stars.map((s, i) => (
          <circle key={i} cx={s.x.toFixed(1)} cy={s.y.toFixed(1)} r={s.r.toFixed(2)} />
        ))}
      </g>
      {scene.draw(`url(#${id}-glow)`)}
    </svg>
  );
});

interface Scene {
  readonly sky: readonly [string, string, string];
  readonly glow: string;
  readonly draw: (glow: string) => React.ReactNode;
}

const SCENES: Record<string, Scene> = {
  'blood-moon': {
    sky: ['#12030a', '#4a0b1c', '#1a0610'],
    glow: '#ff4d5e',
    draw: (glow) => (
      <>
        <circle cx="112" cy="34" r="40" fill={glow} />
        <circle cx="112" cy="34" r="17" fill="#e0384d" />
        <circle cx="106" cy="30" r="4" fill="#b02436" opacity="0.6" />
        <circle cx="118" cy="40" r="2.6" fill="#b02436" opacity="0.6" />
        <path
          d="M0 78 L14 62 L20 70 L30 50 L38 66 L52 58 L60 70 L76 56 L90 72 L104 60 L118 74 L134 58 L146 70 L160 64 V100 H0Z"
          fill="#0b0207"
        />
        <path d="M0 88 Q40 80 80 88 T160 86 V100 H0Z" fill="#050104" />
      </>
    ),
  },
  'heavy-fog': {
    sky: ['#1b2230', '#47566b', '#2a3342'],
    glow: '#d6e2f0',
    draw: (glow) => (
      <>
        <circle cx="46" cy="30" r="26" fill={glow} opacity="0.5" />
        <path
          d="M0 70 L20 54 L36 64 L56 48 L76 62 L96 50 L120 64 L140 52 L160 60 V100 H0Z"
          fill="#202834"
          opacity="0.8"
        />
        {[52, 64, 76, 88].map((y, i) => (
          <ellipse
            key={y}
            cx={40 + i * 26}
            cy={y}
            rx="90"
            ry="7"
            fill="#c7d3e2"
            opacity={0.18 + i * 0.06}
          />
        ))}
      </>
    ),
  },
  'knights-kingdom': {
    sky: ['#0d1a33', '#355a8c', '#e7b86a'],
    glow: '#ffe3a3',
    draw: (glow) => (
      <>
        <circle cx="80" cy="74" r="44" fill={glow} />
        <path
          d="M30 100 V58 h6 v-6 h5 v6 h6 v-6 h5 v6 h6 V44 h8 v-8 h6 v8 h8 v14 h6 v-6 h5 v6 h6 v-6 h5 v6 h6 V100Z"
          fill="#0b1426"
        />
        <path d="M62 36 V22" stroke="#0b1426" strokeWidth="1.2" />
        <path d="M62 22 h12 l-3 3 l3 3 h-12Z" fill="#5b84b1" />
        <path d="M0 90 Q40 84 80 90 T160 88 V100 H0Z" fill="#070d1a" />
      </>
    ),
  },
  'wind-festival': {
    sky: ['#0e1236', '#2f3f8f', '#53c3c4'],
    glow: '#c8fff4',
    draw: (glow) => (
      <>
        <circle cx="122" cy="26" r="20" fill={glow} opacity="0.6" />
        {[30, 44, 58].map((y, i) => (
          <path
            key={y}
            d={`M-5 ${y} C 30 ${y - 12}, 60 ${y + 12}, 95 ${y} S 150 ${y - 10}, 170 ${y}`}
            fill="none"
            stroke="#e8fff9"
            strokeWidth={1.6 - i * 0.3}
            opacity={0.75 - i * 0.15}
            strokeLinecap="round"
          />
        ))}
        {[18, 40, 66, 90, 112, 138].map((x, i) => (
          <g key={x} transform={`translate(${x} ${20 + ((i * 17) % 40)}) rotate(${i * 35})`}>
            <ellipse rx="2.4" ry="1.1" fill="#ffc7e1" />
          </g>
        ))}
        <path d="M0 80 C 30 70, 60 76, 90 70 S 140 72, 160 68 V100 H0Z" fill="#0a1030" />
      </>
    ),
  },
  'chaotic-battlefield': {
    sky: ['#14051f', '#3b1066', '#0b2a3a'],
    glow: '#b88cff',
    draw: (glow) => (
      <>
        <circle cx="80" cy="46" r="46" fill={glow} opacity="0.6" />
        {[30, 22, 14].map((r, i) => (
          <path
            key={r}
            d={`M${80 + r} 46 A ${r} ${r * 0.6} ${i * 30} 1 1 ${80 - r * 0.6} ${46 - r * 0.4}`}
            fill="none"
            stroke={i % 2 === 0 ? '#7cf0e0' : '#ff7ad1'}
            strokeWidth="1.6"
            strokeLinecap="round"
            opacity="0.85"
          />
        ))}
        <path
          d="M0 76 L30 70 L44 80 L62 68 L80 82 L98 66 L116 80 L136 70 L160 78 V100 H0Z"
          fill="#08030f"
        />
        <path
          d="M62 68 L70 90 M98 66 L92 92 M30 70 L26 94"
          stroke="#b88cff"
          strokeWidth="0.7"
          opacity="0.7"
        />
      </>
    ),
  },
};

/** Neutral fallback for events this client has no scene for. */
const ARENA: Scene = {
  sky: ['#0b0a14', '#2e2850', '#161329'],
  glow: '#e8c27a',
  draw: (glow) => (
    <>
      <ellipse cx="80" cy="84" rx="90" ry="22" fill={glow} opacity="0.4" />
      <path d="M0 84 Q80 70 160 84 V100 H0Z" fill="#07060d" />
    </>
  ),
};
