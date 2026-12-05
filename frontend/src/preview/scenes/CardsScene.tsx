import { useState, type CSSProperties } from 'react';

import { FactionEmblem } from '../../art/FactionEmblem';
import { factionStyle } from '../../art/factions';
import { CardBack } from '../../components/CardBack';
import { CharacterCard, type CharacterCardState } from '../../components/CharacterCard';
import { effectsText } from '../../components/effectText';
import { EventCard } from '../../components/EventCard';
import { MagicCard, type MagicCardState } from '../../components/MagicCard';
import { CONTENT, character, charactersOf, FACTIONS, lookOf, magic } from '../demoData';
import scene from '../../screens/page.module.css';
import styles from './CardsScene.module.css';

const SWATCHES = [
  { key: 'primary', label: 'Primary' },
  { key: 'secondary', label: 'Accent' },
  { key: 'glow', label: 'Glow' },
  { key: 'deep', label: 'Deep' },
] as const;

const CHARACTER_STATES: { state: CharacterCardState; label: string; note: string }[] = [
  { state: 'idle', label: 'Playable', note: 'Hover lifts it; click or Enter selects' },
  { state: 'selected', label: 'Selected', note: 'Gold frame and check mark' },
  { state: 'consumed', label: 'Fought', note: 'Used this set, win or lose' },
  { state: 'disabled', label: 'Unavailable', note: 'Not selectable right now' },
];

const MAGIC_STATES: { state: MagicCardState; label: string }[] = [
  { state: 'idle', label: 'Ready' },
  { state: 'selected', label: 'Committed' },
  { state: 'used', label: 'Used this set' },
  { state: 'disabled', label: 'Unavailable' },
];

export function CardsScene() {
  const [picked, setPicked] = useState(false);
  return (
    <div className={scene.scene}>
      <header className={scene.header}>
        <p className={scene.eyebrow}>Card gallery</p>
        <h1 className={scene.title}>Factions, fighters and magic</h1>
        <p className={scene.lede}>
          Every card of the current ruleset ({CONTENT.rulesetVersion}), drawn from a snapshot of the
          server&apos;s public content. Stats, synergies and effects are the server&apos;s values.
        </p>
      </header>

      <section className={scene.section} aria-labelledby="factions-title">
        <h2 id="factions-title" className={scene.sectionTitle}>
          Factions
        </h2>
        <div className={styles.factionGrid}>
          {FACTIONS.map((faction) => {
            const style = factionStyle(faction);
            const roster = CONTENT.rosterSynergies.find((s) => s.faction === faction);
            const orders = CONTENT.battleOrderSynergies.filter((s) => s.fromFaction === faction);
            return (
              <article key={faction} className={styles.faction} data-faction={faction}>
                <div className={styles.factionHead}>
                  <FactionEmblem faction={faction} size={64} />
                  <div>
                    <h3 className={styles.factionName}>{faction}</h3>
                    <p className={styles.motto}>{style.motto}</p>
                  </div>
                </div>
                <ul className={styles.swatches} aria-label={`${faction} palette`}>
                  {SWATCHES.map(({ key, label }) => (
                    <li key={key} className={styles.swatch}>
                      <span className={styles.chip} data-swatch={key} aria-hidden="true" />
                      <span className={styles.swatchLabel}>{label}</span>
                      <code className={styles.hex}>{style.colors[key]}</code>
                    </li>
                  ))}
                </ul>
                <dl className={styles.rules}>
                  {roster !== undefined && (
                    <div>
                      <dt>Roster synergy</dt>
                      {roster.tiers.map((tier) => (
                        <dd key={tier.name}>
                          <strong>{tier.name}</strong> · {tier.minimumCount}+ drafted:{' '}
                          {effectsText(tier.effects)}
                        </dd>
                      ))}
                    </div>
                  )}
                  {orders.map((order) => (
                    <div key={order.id}>
                      <dt>Battle order</dt>
                      <dd>
                        <strong>{order.name}</strong> · {order.toFaction} after a{' '}
                        {order.fromFaction}: {effectsText(order.effects)}
                      </dd>
                    </div>
                  ))}
                </dl>
              </article>
            );
          })}
        </div>
      </section>

      <section className={scene.section} aria-labelledby="characters-title">
        <h2 id="characters-title" className={scene.sectionTitle}>
          Characters · {CONTENT.characters.length}
        </h2>
        {FACTIONS.map((faction) => (
          <div key={faction} className={styles.row} data-faction={faction}>
            <h3 className={styles.rowTitle}>
              <FactionEmblem faction={faction} size={28} />
              {faction}
              <span className={styles.count}>{charactersOf(faction).length} cards</span>
            </h3>
            <ul className={styles.cards}>
              {charactersOf(faction).map((card) => (
                <li key={card.id}>
                  <CharacterCard card={card} size="md" />
                </li>
              ))}
            </ul>
          </div>
        ))}
      </section>

      <section className={scene.section} aria-labelledby="states-title">
        <h2 id="states-title" className={scene.sectionTitle}>
          Card states
        </h2>
        <ul className={styles.states}>
          {CHARACTER_STATES.map(({ state, label, note }) => {
            const shown = state === 'idle' && picked ? 'selected' : state;
            return (
              <li key={state} className={styles.state}>
                <CharacterCard
                  card={character('mage_storm_caller')}
                  size="md"
                  state={shown}
                  onSelect={
                    state === 'idle'
                      ? () => {
                          setPicked((p) => !p);
                        }
                      : undefined
                  }
                />
                <span className={styles.stateLabel}>{label}</span>
                <span className={scene.caption}>
                  {state === 'idle' ? `${note} (try it)` : note}
                </span>
              </li>
            );
          })}
        </ul>
      </section>

      <section className={scene.section} aria-labelledby="magic-title">
        <h2 id="magic-title" className={scene.sectionTitle}>
          Magic · {CONTENT.magic.length}
        </h2>
        <ul className={styles.cards}>
          {CONTENT.magic.map((card) => (
            <li key={card.id}>
              <MagicCard card={card} {...lookOf(card.effects)} size="md" />
            </li>
          ))}
        </ul>
        <ul className={styles.states}>
          {MAGIC_STATES.map(({ state, label }) => (
            <li key={state} className={styles.state}>
              <MagicCard card={magic('spell-shield')} tone="ward" size="sm" state={state} />
              <span className={styles.stateLabel}>{label}</span>
            </li>
          ))}
        </ul>
      </section>

      <section className={scene.section} aria-labelledby="backs-title">
        <h2 id="backs-title" className={scene.sectionTitle}>
          Hidden cards
        </h2>
        <div className={styles.backs}>
          <div className={styles.hand}>
            {[0, 1, 2, 3, 4].map((i) => (
              <span key={i} className={styles.handCard} style={{ '--i': i - 2 } as CSSProperties}>
                <CardBack size="md" label={`Opponent card ${i + 1}, hidden`} />
              </span>
            ))}
          </div>
          <p className={scene.caption}>
            The opponent&apos;s draft, unused fighters, unrevealed magic and committed choices only
            ever appear as card backs. The server never sends their faces before the reveal.
          </p>
        </div>
      </section>

      <section className={scene.section} aria-labelledby="events-title">
        <h2 id="events-title" className={scene.sectionTitle}>
          Battlefield events · {CONTENT.events.length}
        </h2>
        <ul className={styles.events}>
          {CONTENT.events.map((event) => (
            <li key={event.id}>
              <EventCard event={event} size="md" />
            </li>
          ))}
        </ul>
      </section>
    </div>
  );
}
