package com.example.fairrandomsessionservice.Service;

import com.example.fairrandomsessionservice.model.Timeslot;
import com.example.fairrandomsessionservice.repository.TimeslotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TimeslotDAO {
    @Autowired
    private TimeslotRepository repository;

    public Timeslot save(Timeslot timeslot){
        repository.save(timeslot);
        return timeslot;
    }
    public void delete(Timeslot timeslot){
        repository.delete(timeslot);
    }
    public Object findByID(int id){
        return repository.findById(id);
    }
    public List<Timeslot> getAllTimeslots(){
        return (List<Timeslot>) repository.findAll();
    }
}
