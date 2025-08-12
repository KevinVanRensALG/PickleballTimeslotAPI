package com.example.fairrandomsessionservice.Controller;

import com.example.fairrandomsessionservice.Service.TimeslotDAO;
import com.example.fairrandomsessionservice.model.Timeslot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TimeslotController {
    @Autowired
    private TimeslotDAO timeslotDAO;
    @GetMapping("/timeslot/{id}")
    public Object getTimeslot(@PathVariable int id){
        return timeslotDAO.findByID(id);
    }

    @GetMapping("/timeslots")
    public List<Timeslot> getTimeslot(){
        return timeslotDAO.getAllTimeslots();
    }

    @PostMapping("/timeslot/save")
    public Timeslot save(@RequestBody Timeslot timeslot){
        return timeslotDAO.save(timeslot);
    }
}
