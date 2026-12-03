import { useQuery } from '@tanstack/react-query';
import { useState } from 'react';

import { useServices } from '../app/servicesContext';

/** Development landing page until the game screens (F3) exist: backend status and local data. */
export function DevHome() {
  const services = useServices();
  const content = useQuery({ queryKey: ['content'], queryFn: () => services.api.getContent() });
  const [stored, setStored] = useState(() => services.index.list().length);

  return (
    <main>
      <h1>ArcClash</h1>
      <p>Development build — local use only.</p>
      <section aria-labelledby="server">
        <h2 id="server">Server</h2>
        {content.isPending && <p>Connecting…</p>}
        {content.isError && <p role="alert">{content.error.message}</p>}
        {content.data && (
          <p>
            Connected · ruleset {content.data.rulesetVersion} · {content.data.characters.length}{' '}
            characters · {content.data.magic.length} magic cards
          </p>
        )}
      </section>
      <section aria-labelledby="local">
        <h2 id="local">This browser</h2>
        <p>{stored} stored match(es).</p>
        <button
          type="button"
          onClick={() => {
            services.forgetAll();
            setStored(0);
          }}
        >
          Forget stored matches and credentials
        </button>
      </section>
    </main>
  );
}
