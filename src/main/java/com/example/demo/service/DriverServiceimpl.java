package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.convotor.DriverMapper;
import com.example.demo.dto.Driverdto;
import com.example.demo.entity.DriverEntity;
import com.example.demo.repo.DriverRepo;

@Service
public class DriverServiceimpl implements DriverService {
	
	@Autowired
	private DriverRepo driverrepo;
	
	@Autowired
	private DriverMapper drivermapper;

	@Override
	public Driverdto createdriver(Driverdto driverdto) {
		DriverEntity save = driverrepo.save(drivermapper.convertEntity(driverdto));
		
		return drivermapper.convertdto(save);
	}

	@Override
	public String deleteDriver(Long id) {
		int count=0;
		if(driverrepo.findById(id)!=null) {
		driverrepo.deleteById(id);
		count++;
		}
		return count>0 ?id+" Sucessfully delete driver...":id+" Driver is not deleted...";
	}

	@Override
	public Driverdto getDriver(Long bookingid) {
		Optional<DriverEntity> bookingId = driverrepo.findByBookingId(bookingid);
		
		return drivermapper.convertdto(bookingId.get());
	}

	@Override
	public List<Driverdto> getAllDriver() {
		List<Driverdto> driverlist=new ArrayList<>();
		Iterable<DriverEntity> all = driverrepo.findAll();
		for(DriverEntity driverentiy: all) {
			driverlist.add(drivermapper.convertdto(driverentiy));
		}
		return driverlist;
	}

	

	@Override
	public Driverdto updateDriver(Long driverid,Driverdto driverdto) {
		DriverEntity save =null;
		if(driverrepo.findById(driverid)!=null) {
			DriverEntity convertEntity = drivermapper.convertEntity(driverdto);
			convertEntity.setDriverId(driverid);
			 save = driverrepo.save(convertEntity);
		}
		return drivermapper.convertdto(save);
	}

}
