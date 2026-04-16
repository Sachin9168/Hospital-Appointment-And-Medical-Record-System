package com.hospitalmanagement.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.hospitalmanagement.entity.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {

	/* -- check patient by id --- */
	Boolean existsByPatientId(Integer id);

	/* -- Phone is exists or not --- */
	Boolean existsByContactNum(Long contactNum);

	/* --- Email is exist or not ---- */
	Boolean existsByEmail(String email);

	/*--- Get patient By contact number ---*/
	@Query("Select p from Patient p where p.contactNum=?1")
	Patient getPatientByContactNo(Long contactNum);

	/* --- get patient by age greater than particular age --- */
	@Query("Select p from Patient p where p.age > ?1")
	List<Patient> getPatientsByAgeGreaterThanValue(Integer age);

}
