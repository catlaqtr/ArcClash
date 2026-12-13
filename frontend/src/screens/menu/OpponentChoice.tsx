import { useId } from 'react';

import type { CpuOpponentChoice } from '../../api/client';
import type { CpuOptions } from '../../api/practiceSchemas';
import styles from './Menu.module.css';
import { RANDOM } from './opponentChoiceState';

/**
 * E7: the CPU opponent of a development match: one of five difficulties, a personality (or a
 * random one) and one of the CPU decks (or a random one), each with its description. A random
 * personality or deck stays hidden until the match is over; the CPU never sees the player's deck.
 */
export function OpponentChoice({
  options,
  value,
  onChange,
}: {
  options: CpuOptions;
  value: CpuOpponentChoice;
  onChange: (choice: CpuOpponentChoice) => void;
}) {
  const id = useId();
  const difficulty = options.difficulties.find((d) => d.id === value.difficulty);
  const personality = options.personalities.find((p) => p.id === value.personality);
  const deck = options.decks.find((d) => d.id === value.deck);
  const suggested =
    deck === undefined
      ? undefined
      : options.personalities.find((p) => p.id === deck.suggestedPersonality);

  return (
    <fieldset className={styles.opponent} aria-labelledby={`${id}-legend`}>
      <legend id={`${id}-legend`} className={styles.opponentLegend}>
        CPU opponent
      </legend>
      <div className={styles.developmentField}>
        <label htmlFor={`${id}-difficulty`}>Difficulty</label>
        <select
          id={`${id}-difficulty`}
          value={value.difficulty}
          aria-describedby={`${id}-difficulty-note`}
          onChange={(e) => {
            onChange({ ...value, difficulty: e.target.value });
          }}
        >
          {options.difficulties.map((d) => (
            <option key={d.id} value={d.id}>
              {d.name}
            </option>
          ))}
        </select>
        <p id={`${id}-difficulty-note`} className={styles.developmentNote}>
          {difficulty?.description}
        </p>
      </div>
      <div className={styles.developmentField}>
        <label htmlFor={`${id}-personality`}>Personality</label>
        <select
          id={`${id}-personality`}
          value={value.personality}
          aria-describedby={`${id}-personality-note`}
          onChange={(e) => {
            onChange({ ...value, personality: e.target.value });
          }}
        >
          <option value={RANDOM}>Random (revealed after the match)</option>
          {options.personalities.map((p) => (
            <option key={p.id} value={p.id}>
              {p.name}
            </option>
          ))}
        </select>
        <p id={`${id}-personality-note`} className={styles.developmentNote}>
          {personality === undefined
            ? 'One of the six personalities, drawn by the server and shown when the match is over.'
            : personality.description}
        </p>
      </div>
      <div className={styles.developmentField}>
        <label htmlFor={`${id}-deck`}>CPU deck</label>
        <select
          id={`${id}-deck`}
          value={value.deck}
          aria-describedby={`${id}-deck-note`}
          onChange={(e) => {
            onChange({ ...value, deck: e.target.value });
          }}
        >
          <option value={RANDOM}>Random (revealed after the match)</option>
          {options.decks.map((d) => (
            <option key={d.id} value={d.id}>
              {d.name} · {d.primaryFactions.join(' + ')}
            </option>
          ))}
        </select>
        <div id={`${id}-deck-note`} className={styles.developmentNote}>
          {deck === undefined ? (
            <p className={styles.opponentText}>
              One of the {options.decks.length} CPU decks, drawn by the server and shown when the
              match is over.
            </p>
          ) : (
            <dl className={styles.opponentDeck}>
              <dt>Archetype</dt>
              <dd>
                {deck.archetype} · {deck.primaryFactions.join(' + ')}
                {deck.splashFaction === null ? '' : `, splash ${deck.splashFaction}`}
              </dd>
              <dt>Theme</dt>
              <dd>{deck.theme}</dd>
              <dt>Strengths</dt>
              <dd>{deck.strengths}</dd>
              <dt>Weaknesses</dt>
              <dd>{deck.weaknesses}</dd>
              {deck.intendedChain !== null && (
                <>
                  <dt>Chain</dt>
                  <dd>{deck.intendedChain}</dd>
                </>
              )}
              {suggested !== undefined && (
                <>
                  <dt>Suits</dt>
                  <dd>{suggested.name}</dd>
                </>
              )}
            </dl>
          )}
        </div>
      </div>
    </fieldset>
  );
}
