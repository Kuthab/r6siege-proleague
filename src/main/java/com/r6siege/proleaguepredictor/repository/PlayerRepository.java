package com.r6siege.proleaguepredictor.repository;

import com.r6siege.proleaguepredictor.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {

    Optional<Player> findByUsernameAndPlatform(String username, String platform);
}
