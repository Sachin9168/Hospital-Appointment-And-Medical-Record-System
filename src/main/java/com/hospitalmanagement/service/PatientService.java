package com.hospitalmanagement.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.hospitalmanagement.dto.ResponseStructure;
import com.hospitalmanagement.entity.Patient;
import com.hospitalmanagement.exception.NoResourceFoundException;
import com.hospitalmanagement.repository.PatientRepository;

@Service
public class PatientService {
	@Autowired
	private PatientRepository patientRepository;

	/* --- Registered patient in database --- */
	public ResponseEntity<ResponseStructure<Patient>> registerPatient(Patient patient) {

		ResponseStructure<Patient> response = new ResponseStructure<Patient>();

		Long contactNo = patient.getContactNum();
		Integer countContactNo = String.valueOf(contactNo).length();
		String email = patient.getEmail();

		Boolean contactNum = patientRepository.existsByContactNum(contactNo);
		Boolean vEmail = patientRepository.existsByEmail(email);

		if (vEmail)
			throw new DataIntegrityViolationException("Email should be unique");
		if ((!contactNum) && countContactNo == 10) {
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("patient registered successfully in database");
			response.setData(patientRepository.save(patient));

			return new ResponseEntity<ResponseStructure<Patient>>(response, HttpStatus.CREATED);
		} else
			throw new DataIntegrityViolationException(
					"Contact no should be unique and it's length should be exactly 10");
	}

	/* --- get all patients --- */
	public ResponseEntity<ResponseStructure<List<Patient>>> getAllPatients() {

		ResponseStructure<List<Patient>> response = new ResponseStructure<List<Patient>>();

		List<Patient> patients = patientRepository.findAll();

		if (patients.isEmpty())
			throw new NoResourceFoundException("Patients is not found in database");

		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("all patients retrieved successfully");
		response.setData(patients);

		return new ResponseEntity<ResponseStructure<List<Patient>>>(response, HttpStatus.OK);
	}

	/* --- get patient by id --- */
	public ResponseEntity<ResponseStructure<Patient>> getPatientById(Integer id) {

		ResponseStructure<Patient> response = new ResponseStructure<Patient>();

		Optional<Patient> opt = patientRepository.findById(id);

		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Patient with patient id: " + id + " retrieved successfully");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Patient>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("Patient id is not present in database");
	}

	/* --- update Patient record in database --- */
	public ResponseEntity<ResponseStructure<Patient>> updatePatient(Patient patient) {

		ResponseStructure<Patient> response = new ResponseStructure<Patient>();

		if (patient.getPatientId() == null)
			throw new DataIntegrityViolationException("patient id must be passed to update a record");

		Optional<Patient> opt = patientRepository.findById(patient.getPatientId());
		if (opt.isPresent()) {

			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Patient with patient id: " + patient.getPatientId() + " updated successfully");
			response.setData(patientRepository.save(patient));
			return new ResponseEntity<ResponseStructure<Patient>>(response, HttpStatus.CREATED);
		} else
			throw new NoResourceFoundException("id is not present in database so patient can't be updated");
	}

	/* --- delete patient record in database --- */
	public ResponseEntity<ResponseStructure<String>> deletePatient(Integer id) {

		ResponseStructure<String> response = new ResponseStructure<String>();

		Optional<Patient> opt = patientRepository.findById(id);

		if (opt.isPresent()) {
			patientRepository.delete(opt.get());
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Patient with patient id: " + id + " updated successfully");
			response.setData("Success");

			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.CREATED);
		} else
			throw new NoResourceFoundException("patient id is not presentin database");
	}

	/* --- get patient by contact number --- */
	public ResponseEntity<ResponseStructure<Patient>> getPatientByContactNum(Long contactNum) {

		ResponseStructure<Patient> response = new ResponseStructure<Patient>();

		Patient patient = patientRepository.getPatientByContactNo(contactNum);

		if (patient.getPatientId() == null)
			throw new DataIntegrityViolationException("No patient is found with contact num: " + contactNum);

		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Patient with contact num: " + contactNum + " retrieved successfully");
		response.setData(patient);

		return new ResponseEntity<ResponseStructure<Patient>>(response, HttpStatus.OK);
	}

	/* --- get patient by age greater than --- */
	public ResponseEntity<ResponseStructure<List<Patient>>> getPatientsByAgeGreaterThan(Integer age) {

		ResponseStructure<List<Patient>> response = new ResponseStructure<List<Patient>>();

		List<Patient> patients = patientRepository.getPatientsByAgeGreaterThanValue(age);

		if (patients.isEmpty())
			throw new NoResourceFoundException("Patients are not present in database");

		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All patients greater than age: " + age + " retrieved successfully");
		response.setData(patients);

		return new ResponseEntity<ResponseStructure<List<Patient>>>(response, HttpStatus.OK);
	}
}
