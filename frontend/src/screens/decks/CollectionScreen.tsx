import { useState } from 'react';

import { useDevelopmentContent } from '../../app/useContent';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import { StatusPanel } from '../../components/StatusPanel';
import { useCollection } from '../../decks/hooks';
import page from '../page.module.css';
import { CardDetails } from './CardDetails';
import { CollectionBrowser } from './CollectionBrowser';
import type { CardRef } from './deckUi';
import styles from './Decks.module.css';

/** `/collection`: browse every card of a ruleset that accepts custom decks, without a deck. */
export function CollectionScreen() {
  const development = useDevelopmentContent();
  const packs = development.data?.packs ?? [];
  const [chosen, setChosen] = useState<string | null>(null);
  const pack =
    packs.find((p) => p.id === chosen) ?? packs.find((p) => p.id === 'dev-e5-wave1') ?? packs[0];
  const collection = useCollection(pack?.rulesetVersion ?? null);
  const [details, setDetails] = useState<CardRef | null>(null);

  if (development.isPending) {
    return (
      <StatusPanel tone="loading" title="Loading the collection…">
        <p>Asking the server which cards are available.</p>
      </StatusPanel>
    );
  }
  if (pack === undefined) {
    return (
      <StatusPanel
        tone="info"
        title="No collection to browse here"
        actions={<PlaqueLink to="/deck">Starter deck</PlaqueLink>}
      >
        <p>
          Standard matches use the fixed starter deck. The collection lists development content,
          which this server has switched off.
        </p>
      </StatusPanel>
    );
  }

  return (
    <div className={page.scene}>
      <header className={page.header}>
        <p className={page.eyebrow}>Collection</p>
        <h1 className={page.title}>{collection.data?.label ?? pack.label}</h1>
        <p className={page.lede}>
          Every card is available to every player. Open a card for its full rules.
        </p>
        {packs.length > 1 && (
          <label className={styles.field}>
            <span>Cards from</span>
            <select
              value={pack.id}
              onChange={(e) => {
                setChosen(e.target.value);
              }}
            >
              {packs.map((p) => (
                <option key={p.id} value={p.id}>
                  {p.label}
                </option>
              ))}
            </select>
          </label>
        )}
      </header>
      {collection.data == null ? (
        collection.isError ? (
          <StatusPanel
            tone="error"
            title="The cards could not be loaded"
            actions={
              <PlaqueButton
                onClick={() => {
                  void collection.refetch();
                }}
              >
                Try again
              </PlaqueButton>
            }
          >
            <p>Check that the backend is running, then try again.</p>
          </StatusPanel>
        ) : (
          <StatusPanel tone="loading" title="Loading the cards…">
            <p>Reading {pack.label}.</p>
          </StatusPanel>
        )
      ) : (
        <>
          <CollectionBrowser collection={collection.data} deck={null} onDetails={setDetails} />
          {details !== null && (
            <CardDetails
              collection={collection.data}
              card={details}
              deck={null}
              onClose={() => {
                setDetails(null);
              }}
            />
          )}
        </>
      )}
    </div>
  );
}
