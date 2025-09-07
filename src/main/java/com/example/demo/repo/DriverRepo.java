package com.example.demo.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.DriverEntity;

public interface DriverRepo extends CrudRepository<DriverEntity, Long>{
	
	@Query(value = "select * from driver  where user_id=:bookingid",nativeQuery = true)
	Optional<DriverEntity> findByBookingId(@Param("bookingid") Long bookingid);

}
