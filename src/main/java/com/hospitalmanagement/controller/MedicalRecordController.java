package com.hospitalmanagement.controller;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hospitalmanagement.dto.ResponseStructure;
import com.hospitalmanagement.entity.MedicalRecord;
import com.hospitalmanagement.service.MedicalRecordService;

@RequestMapping("/api/medicalRecord")
@RestController
public class MedicalRecordController {
	@Autowired
	private MedicalRecordService medicalRecordService;

	/* --- create medical record --- */
	@Transactional
	@PostMapping
	public ResponseEntity<ResponseStructure<MedicalRecord>> createMedicalRecord(
			@RequestBody MedicalRecord medicalRecord) {
		return medicalRecordService.createMedicalRecord(medicalRecord);
	}

	/* --- get all medical records --- */
	@GetMapping
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getAllMedicalRecords() {

		return medicalRecordService.getAllMedicalRecords();
	}

	/* --- get medical record by id --- */
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<MedicalRecord>> getMedicalRecordById(@PathVariable Integer id) {
		return medicalRecordService.getMedicalRecordById(id);
	}

	/* --- get medical records by patient id --- */
	@GetMapping("/patient/{id}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordsByPatientId(
			@PathVariable Integer id) {
		return medicalRecordService.getMedicalRecordsByPatientId(id);
	}

	/* --- get medical records by visite date --- */
	@GetMapping("/visitDate/{visitDate}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordsByVisitDate(
			@PathVariable LocalDateTime visitDate) {
		return medicalRecordService.getMedicalRecordsByVisitDate(visitDate);
	}

	/* get medical records by doctor id --- */
	@GetMapping("/doctor/{id}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordsByDoctorId(
			@PathVariable Integer id) {
		return medicalRecordService.getMedicalRecordsByDoctorId(id);
	}

	/* --- update medical record in database --- */
	@Transactional
	@PutMapping
	public ResponseEntity<ResponseStructure<MedicalRecord>> updateMdicalRecord(
			@RequestBody MedicalRecord medicalRecord) {
		return medicalRecordService.updateMedicalRecord(medicalRecord);

	}

}
