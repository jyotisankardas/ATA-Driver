package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.Driverdto;

public interface DriverService {
	
	public Driverdto  createdriver(Driverdto driverdto);
	
	public String deleteDriver( Long id);
	
	public Driverdto getDriver(Long id);
	
	public List<Driverdto> getAllDriver();
	
	public Driverdto updateDriver(Long driverid,Driverdto driver);

}
