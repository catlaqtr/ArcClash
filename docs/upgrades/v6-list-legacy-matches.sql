-- READ-ONLY. Lists matches created before migration V6 (classified LEGACY) and how much draft
-- data each still holds. See docs/upgrades/V6-legacy-matches.md.
SELECT m.id,
       m.mode,
       m.created_at,
       (SELECT COUNT(*) FROM match_draft_offers o WHERE o.match_id = m.id) AS draft_offers,
       (SELECT COUNT(*) FROM match_draft_picks p WHERE p.match_id = m.id) AS draft_picks
FROM matches m
WHERE m.status = 'LEGACY'
ORDER BY m.created_at, m.id;
