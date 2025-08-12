package com.example.fairrandomsessionservice;

import com.example.fairrandomsessionservice.Service.PlayerDOA;
import com.example.fairrandomsessionservice.Service.TimeslotDAO;
import com.example.fairrandomsessionservice.model.Player;
import com.example.fairrandomsessionservice.model.Timeslot;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
class FairRandomSessionServiceApplicationTests {

	@Autowired
	private TimeslotDAO timeslotDAO;
	@Autowired
	private PlayerDOA playerDOA;

	//@Test
	void addTimeslotTest() {
		Timeslot timeslot = new Timeslot();
		timeslot.setStartTime(LocalDateTime.now());
		timeslotDAO.save(timeslot);
	}

	//@Test
	void getTimeslotByIdTest() {
		timeslotDAO.findByID(3);
	}

	//@Test
	void addPlayerTest(){
		Player player = new Player();
		player.setFirstName("Test");
		player.setLastName("Subject");
		playerDOA.save(player);
	}

	//@Test
	void getAllPlayersTest(){
		playerDOA.getAllPlayers();
	}

	@Test
	void addPlayerToTimeslotTest(){
		Player player = new Player();
		player.setFirstName("Test");
		player.setLastName("Subject 2");

		Timeslot timeslot = new Timeslot();
		timeslot.setStartTime(LocalDateTime.now());

		player.getTimeslots().add(timeslot);
		timeslot.getPlayers().add(player);
		timeslotDAO.save(timeslot);
	}

}
