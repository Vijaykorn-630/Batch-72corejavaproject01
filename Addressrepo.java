package com.vcube.AddressService.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.vcube.AddressService.Entity.AddressService;

@Repository
public interface Addressrepo extends JpaRepository<AddressService, Integer> {

	@Query(nativeQuery = true, value = "select ea.id,ea.city,ea.state from address ea join Vijju72 e on e.id=ea.employeeid where ea.employee_id=:employeeId")
	Optional<AddressService> findAddressByEmployeeId(@Param("employeeId") Integer id);

}
