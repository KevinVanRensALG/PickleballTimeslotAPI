package com.example.fairrandomsessionservice.repository;

import com.example.fairrandomsessionservice.model.Timeslot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TimeslotRepository  extends JpaRepository<Timeslot, Integer> {
}
