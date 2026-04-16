package com.hospitalmanagement.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.hospitalmanagement.dto.ResponseStructure;
import com.hospitalmanagement.entity.Department;
import com.hospitalmanagement.entity.Doctor;
import com.hospitalmanagement.exception.NoResourceFoundException;
import com.hospitalmanagement.repository.DepartmentRepository;

@Service
public class DepartmentService {

	@Autowired
	private DepartmentRepository departmentRepository;

	/*-----Save Department record in Database---*/
	public ResponseEntity<ResponseStructure<Department>> saveDepartment(Department department) {

		Boolean departmentName = departmentRepository.existsByDepartmentName(department.getDepartmentName());

		/*-- Id department is already exists in database --*/
		if (departmentName)
			throw new DataIntegrityViolationException("Department is already present in database");

		ResponseStructure<Department> response = new ResponseStructure<Department>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Department created successfully");
		response.setData(departmentRepository.save(department));

		return new ResponseEntity<ResponseStructure<Department>>(response, HttpStatus.CREATED);
	}

	/*---Get all Department records present in database---*/
	public ResponseEntity<ResponseStructure<List<Department>>> getAllDepartment() {

		ResponseStructure<List<Department>> response = new ResponseStructure<List<Department>>();

		List<Department> departments = departmentRepository.findAll();
		if (!departments.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All department records fetched successfully");
			response.setData(departments);

			return new ResponseEntity<ResponseStructure<List<Department>>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("department is not present in database");
	}

	/*---Get Department record by departmentId---*/
	public ResponseEntity<ResponseStructure<Department>> getDepartmentById(Integer id) {

		ResponseStructure<Department> response = new ResponseStructure<Department>();

		Optional<Department> opt = departmentRepository.findById(id);

		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Department record with Id: " + id + " retrived successfully");
			response.setData(opt.get());

			return new ResponseEntity<ResponseStructure<Department>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("Id must be present in database to fetch a record");
	}

	/* Update Department Record in Database */
	public ResponseEntity<ResponseStructure<Department>> updateDepartment(Department department) {

		ResponseStructure<Department> response = new ResponseStructure<Department>();

		if (department.getDepartmentId() == null)
			throw new DataIntegrityViolationException("Id must be pass to update a department record");

		Optional<Department> opt = departmentRepository.findById(department.getDepartmentId());
		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Department record  updated in Database");
			response.setData(departmentRepository.save(department));

			return new ResponseEntity<ResponseStructure<Department>>(response, HttpStatus.CREATED);
		}
		throw new NoResourceFoundException("Id does not found in department  ");
	}

	/*--- Delete Department record present in Database ----*/
	public ResponseEntity<ResponseStructure<String>> deleteDepartement(Integer id) {

		ResponseStructure<String> response = new ResponseStructure<String>();

		List<Doctor> doctors = departmentRepository.getAllDoctor();

		/*--- Checking doctors in department ---*/
		if (doctors.size() > 0)
			throw new DataIntegrityViolationException("doctors are present in database so department can't be deleted");

		Optional<Department> opt = departmentRepository.findById(id);

		if (opt.isPresent()) {
			departmentRepository.delete(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Department record with Id: " + id + " deleted from database");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("department with id: " + id + " is not present in database");
	}

	/*---Find department record by department name---*/
	public ResponseEntity<ResponseStructure<Department>> getDepartmentByDepartmentName(String departmentName) {

		ResponseStructure<Department> response = new ResponseStructure<Department>();

		Department department = departmentRepository.findByDepartmentName(departmentName);

		if (department == null)
			throw new DataIntegrityViolationException(
					"department with department name: " + departmentName + " not present in database");
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Department record with departement name: " + departmentName + " retrieved successfully");
		response.setData(department);

		return new ResponseEntity<ResponseStructure<Department>>(response, HttpStatus.OK);
	}

}