package com.hospitalmanagement.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.hospitalmanagement.entity.Department;
import com.hospitalmanagement.entity.Doctor;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {

	/* -- Check department is exists or not by department id ---*/
	Boolean existsByDepartmentId(Integer id);

	/* --- Check department is available with Department name ---*/
	Boolean existsByDepartmentName(String departmentName);

	/* --- Get all doctors from department  ---*/
	@Query("select d.doctors from Department d")
	List<Doctor> getAllDoctor();

	/* --- Find Department by department name ---*/
	Department findByDepartmentName(String departmentName);

}
