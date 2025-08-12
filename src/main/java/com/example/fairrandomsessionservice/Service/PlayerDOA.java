package com.example.fairrandomsessionservice.Service;

import com.example.fairrandomsessionservice.model.Player;
import com.example.fairrandomsessionservice.model.Timeslot;
import com.example.fairrandomsessionservice.repository.PlayerRepository;
import com.example.fairrandomsessionservice.repository.TimeslotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class PlayerDOA {
    @Autowired
    private PlayerRepository playerRepository;
    @Autowired
    private TimeslotRepository timeslotRepository;

    public Player save(Player player){
        return playerRepository.save(player);
    }

    public List<Player> getAllPlayers(){
        return (List<Player>) playerRepository.findAll();
    }

    public Player assingTimeslotToPlayer(int playerId, int timeslotId) {
        if (playerRepository.findById(playerId).isPresent()){
            Player player = playerRepository.findById(playerId).get();
            if (timeslotRepository.findById(timeslotId).isPresent()){
                Timeslot timeslot = timeslotRepository.findById(timeslotId).get();
                Set<Timeslot> timeslots = player.getTimeslots();
                timeslots.add(timeslot);
                player.setTimeslots(timeslots);
                return playerRepository.save(player);
            }
        }
        return null;
    }

    public Player getPlayerFromTimeslotById(int playerId, int timeslotId) {
        if (playerRepository.findById(playerId).isPresent()&&timeslotRepository.findById(timeslotId).isPresent()){
            Player player = playerRepository.findById(playerId).get();
            if (player.getTimeslots().contains(timeslotRepository.findById(timeslotId).get())){
                return player;
            }
        }
        return null;
    }
}
