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
import com.hospitalmanagement.entity.Patient;
import com.hospitalmanagement.service.PatientService;

@RequestMapping("/api/patient")
@RestController
public class PatientController {
	@Autowired
	private PatientService patientService;

	/* --- Registered patient in database --- */
	@Transactional
	@PostMapping
	public ResponseEntity<ResponseStructure<Patient>> registerPatient(@RequestBody Patient patient) {

		return patientService.registerPatient(patient);
	}
	
	/* --- get all patients --- */
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Patient>>> getAllPatients() {
		return patientService.getAllPatients();
	}
    
	/* --- get patient by id --- */
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Patient>> getPatientById(@PathVariable Integer id) {

		return patientService.getPatientById(id);
	}
    
	/* --- update Patient record in database --- */
	@Transactional
	@PutMapping
	public ResponseEntity<ResponseStructure<Patient>> updatePatient(@RequestBody Patient patient) {

		return patientService.updatePatient(patient);
	}
    
	/* --- delete patient record in database --- */
	@Transactional
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteMapping(@PathVariable Integer id) {
		return patientService.deletePatient(id);
	}
    
	/* --- get patient by contact number --- */
	@GetMapping("/contactNum/{contactNum}")
	public ResponseEntity<ResponseStructure<Patient>> getPatientByContactNum(@PathVariable Long contactNum) {
		return patientService.getPatientByContactNum(contactNum);
	}
    
	/* --- get patient by age greater than --- */
	@GetMapping("/age/{age}")
	public ResponseEntity<ResponseStructure<List<Patient>>> getPatientsByAgeGreaterThan(@PathVariable Integer age) {

		return patientService.getPatientsByAgeGreaterThan(age);
	}

}
