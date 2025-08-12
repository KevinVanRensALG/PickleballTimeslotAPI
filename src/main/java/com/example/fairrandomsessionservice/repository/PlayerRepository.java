package com.example.fairrandomsessionservice.repository;

import com.example.fairrandomsessionservice.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Integer> {
}
