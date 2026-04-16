package com.hospitalmanagement.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.hospitalmanagement.dto.ResponseStructure;
import com.hospitalmanagement.entity.MedicalRecord;
import com.hospitalmanagement.entity.Prescription;
import com.hospitalmanagement.exception.NoResourceFoundException;
import com.hospitalmanagement.repository.MedicalRecordRepository;
import com.hospitalmanagement.repository.PrescriptionRepository;

@Service
public class PrescriptionService {

	@Autowired
	private PrescriptionRepository prescriptionRepository;

	@Autowired
	private MedicalRecordRepository medicalRecordRepository;

	/* --- save prescription in database --- */
	public ResponseEntity<ResponseStructure<Prescription>> createPrescription(Prescription prescription) {

		ResponseStructure<Prescription> response = new ResponseStructure<Prescription>();

		/* -- Medical record is present or not --- */
		Boolean medicalRecordPresent = medicalRecordRepository
				.existsByRecordId(prescription.getMedicalRecord().getRecordId());

		if (!medicalRecordPresent)
			throw new DataIntegrityViolationException("medical record is not found in database");
		
		Optional<MedicalRecord> optional = medicalRecordRepository.findById(prescription.getMedicalRecord().getRecordId());
		if(optional.isPresent()) {
			prescription.setMedicalRecord(optional.get());
		}
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Prescription is saved successfully");
		response.setData(prescriptionRepository.save(prescription));

		return new ResponseEntity<ResponseStructure<Prescription>>(response, HttpStatus.CREATED);

	}

	/* --- get all prescription ---- */
	public ResponseEntity<ResponseStructure<List<Prescription>>> getAllPrescription() {

		ResponseStructure<List<Prescription>> response = new ResponseStructure<List<Prescription>>();

		List<Prescription> prescriptions = prescriptionRepository.findAll();

		if (!prescriptions.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All prescription retrieved successfully");
			response.setData(prescriptions);
			return new ResponseEntity<ResponseStructure<List<Prescription>>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("NO prescription is found in database");
	}

	/* --- get prescription by prescription id ---- */
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionById(Integer id) {

		ResponseStructure<Prescription> response = new ResponseStructure<Prescription>();

		Optional<Prescription> opt = prescriptionRepository.findById(id);
		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Prescription with prescription id: " + id + " 8");
			response.setData(opt.get());

			return new ResponseEntity<ResponseStructure<Prescription>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException(
					"prescription record with prescription id: " + id + " is not present in database");
	}

	/* --- get prescription by medical record id --- */
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionByMedicalRecordId(Integer id) {
		ResponseStructure<Prescription> response = new ResponseStructure<Prescription>();

		Prescription prescription = prescriptionRepository.getPrescriptionByMedicalRecordId(id);
		if (prescription != null) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Patient with medical record id " + id + " retrieved successfully");
			response.setData(prescription);

			return new ResponseEntity<ResponseStructure<Prescription>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("Prescription with medical record id is not present in database");
	}

	/* --- get prescription by patient id ---- */
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionByPatientId(Integer id) {

		ResponseStructure<Prescription> response = new ResponseStructure<Prescription>();

		Prescription prescription = prescriptionRepository.getPrescriptionByPatientId(id);
		if (prescription != null) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("prescription with patient id " + id + " is retrieved successfully");
			response.setData(prescription);

			return new ResponseEntity<ResponseStructure<Prescription>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("Prescription with patient id is not found inn database");
	}
}
