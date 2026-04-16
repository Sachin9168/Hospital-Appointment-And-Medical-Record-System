package com.hospitalmanagement.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hospitalmanagement.dto.ResponseStructure;
import com.hospitalmanagement.entity.Prescription;
import com.hospitalmanagement.service.PrescriptionService;

@RestController
@RequestMapping("/api/prescription")
public class PrescriptionController {

	@Autowired
	private PrescriptionService prescriptionService;
    
	/* --- save prescription in database --- */
	@Transactional
	@PostMapping
	public ResponseEntity<ResponseStructure<Prescription>> createPrescription(@RequestBody Prescription prescription) {
		return prescriptionService.createPrescription(prescription);
	}
    
	/* --- get all prescription ---- */
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Prescription>>> getAllPrescription() {
		return prescriptionService.getAllPrescription();
	}
    
	/* --- get prescription by prescription id ---- */
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionById(@PathVariable Integer id) {
		return prescriptionService.getPrescriptionById(id);
	}
    
	/* --- get prescription by medical record id --- */
	@GetMapping("/medicalRecord/{id}")
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionByMedicalRecordId(@PathVariable Integer id) {

		return prescriptionService.getPrescriptionByMedicalRecordId(id);
	}
	
	/* --- get prescription by patient id ---- */
	@GetMapping("/patient/{id}")
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionByPatientid(@PathVariable Integer id) {

		return prescriptionService.getPrescriptionByPatientId(id);
	}

}
