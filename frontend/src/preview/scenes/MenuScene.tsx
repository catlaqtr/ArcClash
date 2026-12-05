import { PlaqueLink } from '../../components/Plaque';
import { MenuLayout } from '../../screens/menu/MenuLayout';
import { character } from '../demoData';

const SHOWCASE = [
  character('ninja_shadow_blade'),
  character('pirate_storm_captain'),
  character('knight_sun_lancer'),
  character('mage_storm_caller'),
];

export function MenuScene() {
  return (
    <MenuLayout showcase={SHOWCASE} note={<p>Preview: the menu opens the demonstration scenes.</p>}>
      <PlaqueLink to="/preview/draft" variant="primary" size="lg">
        Quick Duel vs CPU
      </PlaqueLink>
      <PlaqueLink to="/preview/duel" size="lg">
        Watch a duel replay
      </PlaqueLink>
      <PlaqueLink to="/preview/cards" size="lg">
        Card gallery
      </PlaqueLink>
    </MenuLayout>
  );
}
