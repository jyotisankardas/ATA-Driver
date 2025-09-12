package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Driverdto;
import com.example.demo.service.DriverService;


@RestController
@RequestMapping("/driver")
public class DriverController {
	
	
	@Autowired
	private DriverService driverservice;
	
	/**
	 * @author jyotisda
	 * @apiNote : Add Driver
	 */
	
	@PreAuthorize("hasAuthority('Administrator')")
	@PostMapping("/create")
	public ResponseEntity<Driverdto> createdriver(@RequestBody Driverdto driverdto){
		Driverdto createdriver = driverservice.createdriver(driverdto);
		
		return new ResponseEntity<Driverdto>(createdriver,HttpStatus.CREATED);
	}
	
	/**
	 * @author jyotisda
	 * @apiNote : Delete Driver
	 */
	@PreAuthorize("hasAuthority('Administrator')")
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteDriver(@PathVariable("id") Long id){
	    String deleteDriver = driverservice.deleteDriver(id);
		return new ResponseEntity<String>(deleteDriver,HttpStatus.OK);
	}
	
	/**
	 * @author jyotisda
	 * @apiNote :View Driver by bookingID
	 */
	@PreAuthorize("hasAuthority('customer') or hasAuthority('Administrator')")
	@GetMapping("/getdriver/{bookingID}") //here bookigid is userid
	public ResponseEntity<Driverdto> getDriver(@PathVariable(name = "bookingID") Long bookingID){
	   Driverdto driver = driverservice.getDriver(bookingID);
		return new ResponseEntity<Driverdto>(driver,HttpStatus.OK);
	}
	
	/**
	 * @author jyotisda
	 * @apiNote :View All Driver
	 */
	@PreAuthorize("hasAuthority('Administrator')")
	@GetMapping("/getAll")
	public ResponseEntity<List<Driverdto>> getAllDriver(){
		List<Driverdto> allDriver = driverservice.getAllDriver();
		return new ResponseEntity<List<Driverdto>>(allDriver,HttpStatus.OK);
	}
	
	@PreAuthorize("hasAuthority('Administrator')")
	@PutMapping("/update")
	public ResponseEntity<Driverdto> updateDriver(@PathVariable(name = "driverid") Long driverid,@RequestBody Driverdto driverdto){
		 Driverdto updateDriver = driverservice.updateDriver(driverid,driverdto);
		return new ResponseEntity<Driverdto>(updateDriver,HttpStatus.OK);
	}
	

}
