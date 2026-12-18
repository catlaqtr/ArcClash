package com.arcclash.backend.match.service;

import com.arcclash.backend.match.entity.MatchEntity;

/**
 * E9: notified in the transaction in which a match completes, while its row is locked, so whatever it
 * records commits or rolls back with the result itself. A listener must not lock a match row (lock
 * order: the match first, then whatever the listener locks).
 */
public interface MatchCompletionListener {
    void matchCompleted(MatchEntity match);
}
