package com.arcclash.backend.match.repository;

import com.arcclash.backend.match.entity.MatchEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MatchRepository extends JpaRepository<MatchEntity, UUID> {

}
