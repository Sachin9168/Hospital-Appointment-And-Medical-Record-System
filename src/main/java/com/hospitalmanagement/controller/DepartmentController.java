package com.hospitalmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hospitalmanagement.dto.ResponseStructure;
import com.hospitalmanagement.entity.Department;
import com.hospitalmanagement.service.DepartmentService;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

	@Autowired
	private DepartmentService departmentService;

	/*-----Save Department record in Database---*/
	@Transactional
	@PostMapping
	public ResponseEntity<ResponseStructure<Department>> saveDepartment(@RequestBody Department department) {

		return departmentService.saveDepartment(department);
	}

	/*---Get all Department records present in database---*/
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Department>>> getAllDepartment() {

		return departmentService.getAllDepartment();
	}

	/*---Get Department record by departmentId---*/
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Department>> getDepartmentById(@PathVariable Integer id) {

		return departmentService.getDepartmentById(id);
	}

	/* Update Department Record in Database */
	@Transactional
	@PutMapping
	public ResponseEntity<ResponseStructure<Department>> updateDepartment(@RequestBody Department department) {

		return departmentService.updateDepartment(department);
	}

	/*--- Delete Department record present in Database ----*/
	@Transactional
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteDepartement(@PathVariable Integer id) {

		return departmentService.deleteDepartement(id);
	}

	/*---Find department record by department name---*/
	@GetMapping("/departmentName/{departmentName}")
	public ResponseEntity<ResponseStructure<Department>> getDepartmentByDepartmentName(
			@PathVariable String departmentName) {

		return departmentService.getDepartmentByDepartmentName(departmentName);
	}

}
