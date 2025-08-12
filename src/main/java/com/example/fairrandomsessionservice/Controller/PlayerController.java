package com.example.fairrandomsessionservice.Controller;

import com.example.fairrandomsessionservice.Service.PlayerDOA;
import com.example.fairrandomsessionservice.model.Player;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PlayerController {
    @Autowired
    private PlayerDOA doa;

    @GetMapping("/players")
    public List<Player> getTimeslot(){
        return doa.getAllPlayers();
    }

    @PostMapping("/player/save")
    public Player save(@RequestBody Player player){
        return doa.save(player);
    }

    @PutMapping("/{playerId}/timeslot/{timeslotId}")
    public Player assingTimeslotToPlayer(
            @PathVariable int playerId,
            @PathVariable int timeslotId
    ){
        return doa.assingTimeslotToPlayer(playerId,timeslotId);
    }

    @GetMapping("/{playerId}/timeslot/{timeslotId}")
    public Player getPlayerFromTimeslotById(
            @PathVariable int playerId,
            @PathVariable int timeslotId
    ){
        return doa.getPlayerFromTimeslotById(playerId,timeslotId);
    }
}
