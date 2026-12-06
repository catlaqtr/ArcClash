import { memo, type ReactNode } from 'react';

import { factionStyle } from './factions';
import { seededRng, type Rng } from './prng';
import { useSvgId } from './useSvgId';

interface PortraitProps {
  /** Seeds every variation: the same id always draws the same portrait. */
  readonly seed: string;
  readonly faction: string;
  readonly initials: string;
  readonly className?: string;
}

interface Palette {
  readonly primary: string;
  readonly secondary: string;
  readonly deep: string;
  readonly glow: string;
  readonly metal: string;
}

/**
 * Original procedural placeholder portrait: a stylised bust silhouette with glowing eyes,
 * faction headgear, a weapon and a backdrop, all chosen deterministically from the seed.
 * Replaceable by real art later without touching the card component.
 */
export const Portrait = memo(function Portrait({
  seed,
  faction,
  initials,
  className,
}: PortraitProps) {
  const id = useSvgId('pt');
  const style = factionStyle(faction);
  const c = style.colors;
  const rng = seededRng(`${seed}:portrait`);

  const disc = { x: rng.range(28, 72), y: rng.range(20, 34), r: rng.range(13, 19) };
  const rays = rng.int(6) + 7;
  const tilt = rng.range(-4.5, 4.5);
  const shoulder = rng.range(30, 37);
  const headX = 50 + rng.range(-1.5, 1.5);
  const ids = {
    sky: `${id}-sky`,
    halo: `${id}-halo`,
    body: `${id}-body`,
    mist: `${id}-mist`,
    accent: `${id}-accent`,
  };

  return (
    <svg
      viewBox="0 0 100 100"
      preserveAspectRatio="xMidYMid slice"
      className={className}
      aria-hidden="true"
      focusable="false"
    >
      <defs>
        <linearGradient id={ids.sky} x1="0" y1="0" x2="0.3" y2="1">
          <stop offset="0" stopColor={c.deep} />
          <stop offset="0.55" stopColor={c.secondary} stopOpacity="0.55" />
          <stop offset="1" stopColor={c.deep} />
        </linearGradient>
        <radialGradient id={ids.halo} cx="0.5" cy="0.5" r="0.5">
          <stop offset="0" stopColor={c.glow} stopOpacity="0.95" />
          <stop offset="0.45" stopColor={c.primary} stopOpacity="0.45" />
          <stop offset="1" stopColor={c.primary} stopOpacity="0" />
        </radialGradient>
        <linearGradient id={ids.body} x1="0" y1="0" x2="0" y2="1">
          <stop offset="0" stopColor="#1c1830" />
          <stop offset="1" stopColor="#06050b" />
        </linearGradient>
        <linearGradient id={ids.accent} x1="0" y1="0" x2="1" y2="1">
          <stop offset="0" stopColor={c.glow} />
          <stop offset="1" stopColor={c.primary} />
        </linearGradient>
        <linearGradient id={ids.mist} x1="0" y1="0" x2="0" y2="1">
          <stop offset="0" stopColor={c.deep} stopOpacity="0" />
          <stop offset="1" stopColor={c.deep} stopOpacity="0.95" />
        </linearGradient>
      </defs>

      <rect width="100" height="100" fill={`url(#${ids.sky})`} />
      <g opacity="0.16" fill={c.glow}>
        {Array.from({ length: rays }, (_, i) => {
          const angle = (i / rays) * Math.PI * 2 + rng.range(0, 0.3);
          const spread = rng.range(0.03, 0.07);
          const far = 140;
          const ax = disc.x + Math.cos(angle - spread) * far;
          const ay = disc.y + Math.sin(angle - spread) * far;
          const bx = disc.x + Math.cos(angle + spread) * far;
          const by = disc.y + Math.sin(angle + spread) * far;
          return (
            <path key={i} d={`M${f(disc.x)} ${f(disc.y)}L${f(ax)} ${f(ay)}L${f(bx)} ${f(by)}Z`} />
          );
        })}
      </g>
      <circle cx={disc.x} cy={disc.y} r={disc.r * 2.4} fill={`url(#${ids.halo})`} />
      <Celestial faction={style.key} disc={disc} palette={c} />
      <Backdrop faction={style.key} rng={rng} palette={c} />
      <Sparks rng={rng} color={c.glow} />

      <g transform={`rotate(${f(tilt)} 50 92)`}>
        <Weapon faction={style.key} rng={rng} palette={c} accent={`url(#${ids.accent})`} />
        <Figure
          faction={style.key}
          rng={rng}
          palette={c}
          body={`url(#${ids.body})`}
          accent={`url(#${ids.accent})`}
          shoulder={shoulder}
          headX={headX}
        />
      </g>

      <rect y="62" width="100" height="38" fill={`url(#${ids.mist})`} />
      <g transform="translate(6 7)">
        <rect
          width="15"
          height="15"
          rx="2"
          fill={c.deep}
          opacity="0.7"
          stroke={c.glow}
          strokeOpacity="0.5"
          strokeWidth="0.6"
        />
        <text
          x="7.5"
          y="10.4"
          textAnchor="middle"
          fontFamily="Cinzel, Georgia, serif"
          fontWeight="700"
          fontSize="7"
          fill={c.glow}
        >
          {initials}
        </text>
      </g>
    </svg>
  );
});

const f = (n: number) => n.toFixed(2);

function Celestial({
  faction,
  disc,
  palette,
}: {
  faction: string;
  disc: { x: number; y: number; r: number };
  palette: Palette;
}) {
  const { x, y, r } = disc;
  switch (faction) {
    case 'Ninja':
      // A crescent moon.
      return (
        <path
          d={`M${f(x)} ${f(y - r)}A${f(r)} ${f(r)} 0 1 0 ${f(x + r * 0.95)} ${f(y + r * 0.3)}A${f(r * 0.8)} ${f(r * 0.8)} 0 1 1 ${f(x)} ${f(y - r)}Z`}
          fill={palette.glow}
          opacity="0.85"
        />
      );
    case 'Mage':
      return (
        <g fill="none" stroke={palette.glow} opacity="0.7">
          <circle cx={x} cy={y} r={r} strokeWidth="0.8" />
          <circle cx={x} cy={y} r={r * 0.72} strokeWidth="0.5" strokeDasharray="1.6 1.2" />
          <circle cx={x} cy={y} r={r * 0.35} fill={palette.glow} opacity="0.5" stroke="none" />
        </g>
      );
    default:
      return (
        <circle
          cx={x}
          cy={y}
          r={r}
          fill={palette.glow}
          opacity={faction === 'Pirate' ? 0.75 : 0.45}
        />
      );
  }
}

function Backdrop({ faction, rng, palette }: { faction: string; rng: Rng; palette: Palette }) {
  const fill = palette.deep;
  switch (faction) {
    case 'Ninja': {
      const stalks = Array.from({ length: 5 }, (_, i) => ({
        x: 6 + i * 22 + rng.range(-5, 5),
        w: rng.range(2, 3.4),
      }));
      return (
        <g fill={fill} opacity="0.85">
          {stalks.map((s, i) => (
            <g key={i}>
              <rect x={s.x} y="30" width={s.w} height="70" />
              {[44, 58, 72, 86].map((y) => (
                <rect
                  key={y}
                  x={s.x - 0.5}
                  y={y}
                  width={s.w + 1}
                  height="1.2"
                  fill={palette.secondary}
                  opacity="0.5"
                />
              ))}
            </g>
          ))}
          <path d="M0 74 L18 66 L38 70 L50 63 L64 70 L84 65 L100 72 L100 100 L0 100Z" />
        </g>
      );
    }
    case 'Pirate':
      return (
        <g>
          <path
            d="M70 30 L71.4 30 L71.4 70 L70 70Z M58 40 L70 34 L70 56Z M72 36 L84 46 L72 54Z"
            fill={fill}
            opacity="0.75"
          />
          {[70, 77, 84].map((y, i) => (
            <path
              key={y}
              d={`M0 ${y} Q 12 ${y - 4} 25 ${y} T 50 ${y} T 75 ${y} T 100 ${y} L100 100 L0 100Z`}
              fill={fill}
              opacity={0.55 + i * 0.15}
            />
          ))}
          <path
            d="M0 70 Q 12 66 25 70 T 50 70 T 75 70 T 100 70"
            fill="none"
            stroke={palette.glow}
            strokeWidth="0.5"
            opacity="0.5"
          />
        </g>
      );
    case 'Knight':
      return (
        <g fill={fill} opacity="0.9">
          <path d="M0 64 h8 v-6 h5 v6 h6 v-6 h5 v6 h6 V50 h4 v-6 h4 v6 h4 v14 h8 v-8 h5 v8 h6 v-6 h5 v6 h8 V48 h5 v-6 h4 v6 h4 v16 h6 V100 H0Z" />
          <rect x="34" y="40" width="1" height="10" fill={palette.glow} opacity="0.6" />
          <path d="M35 40 h8 l-2.5 2.5 l2.5 2.5 h-8Z" fill={palette.primary} />
        </g>
      );
    case 'Mage':
      return (
        <g fill={fill} opacity="0.9">
          {Array.from({ length: 4 }, (_, i) => {
            const x = 8 + i * 26 + rng.range(-4, 4);
            const y = 52 + rng.range(-10, 6);
            return (
              <path
                key={i}
                d={`M${f(x)} ${f(y)} l6 -9 l5 9 l-5 4Z`}
                stroke={palette.glow}
                strokeWidth="0.4"
                strokeOpacity="0.5"
              />
            );
          })}
          <path d="M0 76 C 20 70, 30 74, 50 71 S 80 74, 100 70 V100 H0Z" />
        </g>
      );
    default:
      return <path d="M0 76 H100 V100 H0Z" fill={fill} />;
  }
}

function Sparks({ rng, color }: { rng: Rng; color: string }) {
  return (
    <g fill={color}>
      {Array.from({ length: 9 }, (_, i) => (
        <circle
          key={i}
          cx={f(rng.range(4, 96))}
          cy={f(rng.range(8, 70))}
          r={f(rng.range(0.25, 0.8))}
          opacity={f(rng.range(0.3, 0.8))}
        />
      ))}
    </g>
  );
}

function Weapon({
  faction,
  rng,
  palette,
  accent,
}: {
  faction: string;
  rng: Rng;
  palette: Palette;
  accent: string;
}) {
  const metal = { stroke: '#07060d', strokeWidth: 0.6, strokeLinejoin: 'round' as const };
  const left = rng.next() < 0.5;
  const flip = left ? 'translate(100 0) scale(-1 1)' : undefined;
  switch (faction) {
    case 'Ninja':
      return rng.next() < 0.6 ? (
        <g transform={flip}>
          <path d="M16 98 L82 14 L84.5 15.8 L19 99.5Z" fill={accent} {...metal} />
          <path d="M18 92 L25 97 M14 95 l9 -7" stroke={palette.secondary} strokeWidth="2.6" />
        </g>
      ) : (
        <g transform={flip} fill={accent} {...metal}>
          <path d="M70 26 l4 22 l-2 2 l-6 -21Z" />
          <path d="M80 34 l-2 22 l-2.6 0.6 l1 -23Z" />
        </g>
      );
    case 'Pirate':
      return (
        <g transform={flip}>
          <path d="M22 96 C 30 70, 52 40, 82 22 C 62 42, 42 66, 26 98Z" fill={accent} {...metal} />
          <path d="M18 92 h12 v3 h-12Z" fill={palette.metal} {...metal} />
        </g>
      );
    case 'Knight':
      return rng.next() < 0.5 ? (
        <g>
          <path d="M48.4 0 L51.6 0 L52 44 L48 44Z" fill={accent} {...metal} />
          <path d="M40 44 h20 v3 h-20Z" fill={palette.metal} {...metal} />
        </g>
      ) : (
        <g transform={flip}>
          <path d="M80 2 L82.6 2.5 L70 96 L67.6 95.6Z" fill={accent} {...metal} />
          <path d="M80 2 l4 10 l-6 -1Z" fill={palette.glow} />
          <path d="M77 22 l9 6 l-1 2 l-9 -5Z" fill={palette.primary} />
        </g>
      );
    case 'Mage':
      return (
        <g transform={flip}>
          <path d="M77 26 L79.2 26.4 L74 100 L71.6 99.6Z" fill={palette.metal} {...metal} />
          <circle cx="78.4" cy="21" r="6" fill={palette.glow} opacity="0.35" />
          <path d="M78.4 13 l4 8 l-4 8 l-4 -8Z" fill={accent} {...metal} />
        </g>
      );
    default:
      return null;
  }
}

interface FigureProps {
  readonly faction: string;
  readonly rng: Rng;
  readonly palette: Palette;
  readonly body: string;
  readonly accent: string;
  readonly shoulder: number;
  readonly headX: number;
}

function Figure({ faction, rng, palette, body, accent, shoulder, headX }: FigureProps) {
  const rim = { stroke: palette.glow, strokeOpacity: 0.55, strokeWidth: 0.7 };
  const torso = `M${f(50 - shoulder)} 101C${f(52 - shoulder)} 84 ${f(headX - 15)} 75 ${f(headX)} 75C${f(headX + 15)} 75 ${f(48 + shoulder)} 84 ${f(50 + shoulder)} 101Z`;
  const base: ReactNode = (
    <>
      <path d={torso} fill={body} {...rim} />
      <path d={`M${f(headX - 6)} 62h12l1 14h-14Z`} fill={body} />
    </>
  );
  const eyes = (shape: 'slit' | 'round', y: number, color: string = palette.glow) =>
    shape === 'slit' ? (
      <g fill={color}>
        <path
          d={`M${f(headX - 8)} ${f(y)} L${f(headX - 2.4)} ${f(y - 1)} L${f(headX - 2.8)} ${f(y + 1.2)}Z`}
        />
        <path
          d={`M${f(headX + 8)} ${f(y)} L${f(headX + 2.4)} ${f(y - 1)} L${f(headX + 2.8)} ${f(y + 1.2)}Z`}
        />
      </g>
    ) : (
      <g fill={color}>
        <circle cx={headX - 4.2} cy={y} r="1.3" />
        <circle cx={headX + 4.2} cy={y} r="1.3" />
      </g>
    );
  const head = <ellipse cx={headX} cy="52" rx="11" ry="13" fill={body} {...rim} />;

  switch (faction) {
    case 'Ninja': {
      const tailsRight = rng.next() < 0.5;
      const tail = tailsRight
        ? `M${f(headX + 11)} 47C70 44 78 50 90 42L91 46C80 55 71 50 ${f(headX + 11)} 51Z`
        : `M${f(headX - 11)} 47C30 44 22 50 10 42L9 46C20 55 29 50 ${f(headX - 11)} 51Z`;
      return (
        <g>
          {base}
          <path
            d={`M${f(headX - 15)} 62C${f(headX - 17)} 41 ${f(headX - 9)} 32 ${f(headX)} 32C${f(headX + 9)} 32 ${f(headX + 17)} 41 ${f(headX + 15)} 62L${f(headX + 10)} 72H${f(headX - 10)}Z`}
            fill={body}
            {...rim}
          />
          <ellipse cx={headX} cy="53" rx="9.5" ry="11" fill="#04030a" />
          <path d={tail} fill={palette.primary} opacity="0.9" />
          <path d={`M${f(headX - 12)} 45.5h24v3.6h-24Z`} fill={accent} />
          <path
            d={`M${f(headX - 10)} 55.5h20l-1.5 7.5C${f(headX + 5)} 67 ${f(headX - 5)} 67 ${f(headX - 8.5)} 63Z`}
            fill={palette.secondary}
            opacity="0.95"
          />
          {eyes('slit', 51.5)}
        </g>
      );
    }
    case 'Pirate': {
      const patch = rng.next() < 0.5;
      return (
        <g>
          {base}
          <path
            d={`M${f(headX - 12)} 101L${f(headX)} 86L${f(headX + 12)} 101Z`}
            fill={palette.primary}
            opacity="0.9"
          />
          <path
            d={`M${f(headX - 14)} 77L${f(headX)} 92L${f(headX + 14)} 77L${f(headX + 19)} 101H${f(headX - 19)}Z`}
            fill="none"
            stroke={palette.metal}
            strokeWidth="1.2"
          />
          {head}
          <path
            d={`M${f(headX - 11)} 50C${f(headX - 14)} 58 ${f(headX - 12)} 64 ${f(headX - 15)} 70M${f(headX + 11)} 50C${f(headX + 14)} 58 ${f(headX + 12)} 64 ${f(headX + 15)} 70`}
            stroke={body}
            strokeWidth="3"
            fill="none"
          />
          <path
            d={`M${f(headX - 24)} 45C${f(headX - 15)} 39 ${f(headX - 8)} 42 ${f(headX)} 35C${f(headX + 8)} 42 ${f(headX + 15)} 39 ${f(headX + 24)} 45C${f(headX + 16)} 37 ${f(headX + 12)} 27 ${f(headX)} 27C${f(headX - 12)} 27 ${f(headX - 16)} 37 ${f(headX - 24)} 45Z`}
            fill={body}
            stroke={palette.glow}
            strokeWidth="0.9"
          />
          <circle cx={headX} cy="34" r="1.6" fill={palette.glow} />
          {patch ? (
            <g>
              <path
                d={`M${f(headX - 11)} 46L${f(headX + 11)} 54`}
                stroke="#000"
                strokeWidth="0.8"
              />
              <ellipse cx={headX - 4.2} cy="50.6" rx="2.8" ry="2.2" fill="#000" />
              <circle cx={headX + 4.2} cy="51.5" r="1.3" fill={palette.glow} />
            </g>
          ) : (
            eyes('round', 51.5)
          )}
        </g>
      );
    }
    case 'Knight': {
      const plume = rng.next() < 0.6;
      return (
        <g>
          {base}
          <ellipse
            cx={50 - shoulder + 11}
            cy="84"
            rx="13"
            ry="7.5"
            fill={body}
            stroke={palette.metal}
            strokeWidth="0.9"
            transform={`rotate(-18 ${f(50 - shoulder + 11)} 84)`}
          />
          <ellipse
            cx={50 + shoulder - 11}
            cy="84"
            rx="13"
            ry="7.5"
            fill={body}
            stroke={palette.metal}
            strokeWidth="0.9"
            transform={`rotate(18 ${f(50 + shoulder - 11)} 84)`}
          />
          {plume ? (
            <path
              d={`M${f(headX)} 36C${f(headX + 6)} 22 ${f(headX + 22)} 18 ${f(headX + 30)} 30C${f(headX + 20)} 27 ${f(headX + 10)} 31 ${f(headX + 4)} 40Z`}
              fill={palette.primary}
            />
          ) : (
            <path d={`M${f(headX - 2)} 30h4v10h-4Z`} fill={palette.primary} />
          )}
          <path
            d={`M${f(headX - 12.5)} 63V46C${f(headX - 12.5)} 35 ${f(headX + 12.5)} 35 ${f(headX + 12.5)} 46V63L${f(headX + 6)} 69H${f(headX - 6)}Z`}
            fill={body}
            stroke={palette.metal}
            strokeWidth="1.1"
          />
          <path d={`M${f(headX)} 37V67`} stroke={palette.metal} strokeWidth="0.7" opacity="0.7" />
          <path d={`M${f(headX - 10)} 50.5h20l-1 2.6h-18Z`} fill={palette.glow} />
          {[56, 59, 62].map((y) => (
            <path key={y} d={`M${f(headX + 3)} ${y}h4`} stroke={palette.metal} strokeWidth="0.8" />
          ))}
        </g>
      );
    }
    case 'Mage': {
      const tip = rng.range(10, 18);
      const lean = rng.range(-6, 6);
      const crystalX = rng.next() < 0.5 ? 18 : 82;
      return (
        <g>
          <circle
            cx={headX}
            cy="48"
            r="22"
            fill="none"
            stroke={palette.glow}
            strokeWidth="0.6"
            strokeDasharray="2 1.6"
            opacity="0.7"
          />
          {base}
          <path
            d={`M${f(headX - 9)} 76L${f(headX)} 101L${f(headX + 9)} 76Z`}
            fill={palette.primary}
            opacity="0.7"
          />
          <path
            d={`M${f(headX - 16)} 66C${f(headX - 16)} 50 ${f(headX - 10)} 40 ${f(headX + lean)} ${f(tip)}C${f(headX + 10)} 40 ${f(headX + 16)} 50 ${f(headX + 16)} 66L${f(headX + 10)} 74H${f(headX - 10)}Z`}
            fill={body}
            {...rim}
          />
          <ellipse cx={headX} cy="54" rx="8.5" ry="10" fill="#020407" />
          {eyes('round', 53)}
          <g transform={`translate(${f(crystalX)} 68)`}>
            <circle r="7" fill={palette.glow} opacity="0.25" />
            <path d="M0 -7 L3.6 0 L0 7 L-3.6 0Z" fill={accent} stroke="#07060d" strokeWidth="0.5" />
          </g>
        </g>
      );
    }
    default:
      return (
        <g>
          {base}
          {head}
          {eyes('round', 52)}
        </g>
      );
  }
}
