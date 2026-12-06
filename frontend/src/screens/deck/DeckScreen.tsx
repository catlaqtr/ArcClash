import type { Content } from '../../api/schemas';
import { useContent } from '../../app/useContent';
import { FactionEmblem } from '../../art/FactionEmblem';
import { FACTION_ORDER, factionStyle } from '../../art/factions';
import { lookOf } from '../../art/magicTone';
import { CharacterCard } from '../../components/CharacterCard';
import { CounterDiagram } from '../../components/CounterDiagram';
import { effectsText } from '../../components/effectText';
import { EventCard } from '../../components/EventCard';
import { MagicCard } from '../../components/MagicCard';
import { PlaqueButton } from '../../components/Plaque';
import { STANCE_LABEL } from '../../components/stances';
import { StatusPanel } from '../../components/StatusPanel';
import page from '../page.module.css';
import styles from './Deck.module.css';

/**
 * `/deck`: the starter deck and rules reference new matches use, from the public content endpoint.
 * A running match always shows its own pinned cards from its view, never from this page.
 */
export function DeckScreen() {
  const content = useContent();
  if (content.data === undefined) {
    return content.isError ? (
      <StatusPanel
        tone="error"
        title="The starter deck could not be loaded"
        actions={
          <PlaqueButton
            variant="primary"
            onClick={() => {
              void content.refetch();
            }}
          >
            Try again
          </PlaqueButton>
        }
      >
        <p>Check that the backend is running, then try again.</p>
      </StatusPanel>
    ) : (
      <StatusPanel tone="loading" title="Loading the starter deck…">
        <p>Reading the current content from the server.</p>
      </StatusPanel>
    );
  }
  return <Deck content={content.data} />;
}

function Deck({ content }: { content: Content }) {
  const factions = [
    ...FACTION_ORDER.filter((f) => content.factions.includes(f)),
    ...content.factions.filter((f) => !(FACTION_ORDER as readonly string[]).includes(f)),
  ];
  const charactersOf = (faction: string) =>
    content.characters.filter((c) => c.factions[0] === faction);

  return (
    <div className={page.scene}>
      <header className={page.header}>
        <p className={page.eyebrow}>Ruleset {content.rulesetVersion}</p>
        <h1 className={page.title}>Starter deck</h1>
        <p className={page.lede}>
          Every player brings this deck: {content.characters.length} characters and{' '}
          {content.magic.length} magic cards. Each set you draft five characters from three-card
          offers and choose two magic cards. New matches use this content; a match in progress keeps
          the content it started with.
        </p>
      </header>

      <section className={page.section} aria-labelledby="rules-title">
        <h2 id="rules-title" className={page.sectionTitle}>
          How a duel is decided
        </h2>
        <div className={styles.rules}>
          <CounterDiagram counterBonus={content.counterBonus} className={styles.diagram} />
          <div className={styles.rulesText}>
            <p>
              Both players secretly commit one unplayed fighter, a stance and, optionally, one of
              their two magic cards. Then both are revealed at once and every effect is applied in a
              fixed order.
            </p>
            <p className={styles.formula}>
              Duel Power = final ATK + final DEF + final SPD + the stat of the final stance again +
              counter bonus + direct modifiers
            </p>
            <ul className={styles.cycle}>
              {content.counterCycle.map((rule) => (
                <li key={rule.stance}>
                  {STANCE_LABEL[rule.stance]} beats {STANCE_LABEL[rule.beats]}
                </li>
              ))}
              <li>A successful counter adds {content.counterBonus} Duel Power.</li>
            </ul>
            <p>
              The higher Duel Power wins the duel. A tie goes to the higher final Speed, then to the
              holder of the priority marker. Both fighters are then spent for the rest of the set,
              and the first to three duel wins takes the set.
            </p>
          </div>
        </div>
      </section>

      <section className={page.section} aria-labelledby="factions-title">
        <h2 id="factions-title" className={page.sectionTitle}>
          Factions and synergies
        </h2>
        <div className={styles.factionGrid}>
          {factions.map((faction) => {
            const roster = content.rosterSynergies.find((s) => s.faction === faction);
            const orders = content.battleOrderSynergies.filter((s) => s.fromFaction === faction);
            return (
              <article key={faction} className={styles.faction} data-faction={faction}>
                <div className={styles.factionHead}>
                  <FactionEmblem faction={faction} size={56} />
                  <div>
                    <h3 className={styles.factionName}>{faction}</h3>
                    <p className={styles.motto}>{factionStyle(faction).motto}</p>
                  </div>
                </div>
                <dl className={styles.synergies}>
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
                        <strong>{order.name}</strong> · a {order.toFaction} fighting right after a{' '}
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

      <section className={page.section} aria-labelledby="characters-title">
        <h2 id="characters-title" className={page.sectionTitle}>
          Characters · {content.characters.length}
        </h2>
        {factions.map((faction) => (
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

      <section className={page.section} aria-labelledby="magic-title">
        <h2 id="magic-title" className={page.sectionTitle}>
          Magic · {content.magic.length}
        </h2>
        <ul className={styles.cards}>
          {content.magic.map((card) => (
            <li key={card.id}>
              <MagicCard card={card} {...lookOf(card.effects)} size="md" />
            </li>
          ))}
        </ul>
      </section>

      <section className={page.section} aria-labelledby="events-title">
        <h2 id="events-title" className={page.sectionTitle}>
          Battlefield events · {content.events.length}
        </h2>
        <p className={page.caption}>
          The first duel of a set gets a random event. After each duel, the loser chooses the next
          duel&apos;s event from two drawn at random.
        </p>
        <ul className={styles.events}>
          {content.events.map((event) => (
            <li key={event.id}>
              <EventCard event={event} size="md" />
            </li>
          ))}
        </ul>
      </section>
    </div>
  );
}
