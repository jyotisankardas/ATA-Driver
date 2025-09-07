package com.example.demo.convotor;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.demo.dto.Driverdto;
import com.example.demo.entity.DriverEntity;

@Service
public class DriverMapper {
	
	private final ModelMapper modelmapper;
	
	public DriverMapper(){
		this.modelmapper=new ModelMapper();
	}
	
	public Driverdto convertdto(DriverEntity driverentity) {
		return modelmapper.map(driverentity, Driverdto.class);
	}
	
	public DriverEntity convertEntity(Driverdto driverdto) {
		return modelmapper.map(driverdto, DriverEntity.class);
	}


}
