import type { Stance } from '../api/schemas';
import { StanceIcon } from '../art/Icons';
import { useSvgId } from '../art/useSvgId';
import { BEATS, STANCE_LABEL, STANCES } from './stances';
import styles from './CounterDiagram.module.css';

const NODE: Record<Stance, { x: number; y: number }> = {
  ATTACK: { x: 110, y: 50 },
  SPEED: { x: 184, y: 172 },
  DEFENSE: { x: 36, y: 172 },
};
const R = 25;
const CENTRE = { x: 110, y: (50 + 172 + 172) / 3 };

function arrowPath(from: Stance, to: Stance): string {
  const a = NODE[from];
  const b = NODE[to];
  const dx = b.x - a.x;
  const dy = b.y - a.y;
  const len = Math.hypot(dx, dy);
  const ux = dx / len;
  const uy = dy / len;
  const start = { x: a.x + ux * (R + 6), y: a.y + uy * (R + 6) };
  const end = { x: b.x - ux * (R + 10), y: b.y - uy * (R + 10) };
  // Bow outwards, away from the triangle's centre.
  const mx = (start.x + end.x) / 2;
  const my = (start.y + end.y) / 2;
  const away = Math.hypot(mx - CENTRE.x, my - CENTRE.y);
  const cx = mx + ((mx - CENTRE.x) / away) * 16;
  const cy = my + ((my - CENTRE.y) / away) * 16;
  return `M${start.x.toFixed(1)} ${start.y.toFixed(1)}Q${cx.toFixed(1)} ${cy.toFixed(1)} ${end.x.toFixed(1)} ${end.y.toFixed(1)}`;
}

/**
 * The locked counter cycle: Attack beats Speed, Speed beats Defense, Defense beats Attack.
 * `highlight` emphasises one stance: what it beats (gold) and what beats it (red).
 * `counterBonus` is the ruleset's value; null when the client does not know it for this match
 * (the bonus is then named without a number).
 */
export function CounterDiagram({
  highlight = null,
  counterBonus,
  className,
}: {
  highlight?: Stance | null;
  counterBonus: number | null;
  className?: string;
}) {
  const id = useSvgId('cd');
  const sentence = STANCES.map((s) => `${STANCE_LABEL[s]} beats ${STANCE_LABEL[BEATS[s]]}`).join(
    '. ',
  );
  const bonusText =
    counterBonus === null
      ? 'A successful counter adds bonus Duel Power.'
      : `A successful counter adds ${counterBonus.toString()} Duel Power.`;
  return (
    <figure className={`${styles.figure} ${className ?? ''}`}>
      <svg
        viewBox="0 0 220 222"
        className={styles.svg}
        role="img"
        aria-label={`Counter cycle. ${sentence}. ${bonusText}`}
      >
        <defs>
          <marker
            id={`${id}-head`}
            viewBox="0 0 10 10"
            refX="5"
            refY="5"
            markerWidth="5"
            markerHeight="5"
            orient="auto-start-reverse"
          >
            <path d="M0 0L10 5L0 10Z" fill="context-stroke" />
          </marker>
        </defs>
        {STANCES.map((from) => {
          const to = BEATS[from];
          const state =
            highlight === null
              ? 'idle'
              : highlight === from
                ? 'beats'
                : highlight === to
                  ? 'beaten'
                  : 'dim';
          return (
            <path
              key={from}
              d={arrowPath(from, to)}
              className={styles.arrow}
              data-state={state}
              markerEnd={`url(#${id}-head)`}
            />
          );
        })}
        {counterBonus !== null && (
          <text x={CENTRE.x} y={CENTRE.y + 6} textAnchor="middle" className={styles.bonus}>
            +{counterBonus}
          </text>
        )}
        <text x={CENTRE.x} y={CENTRE.y + 22} textAnchor="middle" className={styles.bonusLabel}>
          counter
        </text>
        {STANCES.map((stance) => {
          const { x, y } = NODE[stance];
          const state = highlight === null ? 'idle' : highlight === stance ? 'active' : 'dim';
          return (
            <g key={stance} className={styles.node} data-stance={stance} data-state={state}>
              <circle cx={x} cy={y} r={R} className={styles.disc} />
              <StanceIcon
                stance={stance}
                x={x - 12}
                y={y - 12}
                width={24}
                height={24}
                className={styles.icon}
              />
              <text
                x={x}
                y={stance === 'ATTACK' ? y - R - 8 : y + R + 17}
                textAnchor="middle"
                className={styles.label}
              >
                {STANCE_LABEL[stance]}
              </text>
            </g>
          );
        })}
      </svg>
      <figcaption className="visually-hidden">{sentence}.</figcaption>
    </figure>
  );
}
