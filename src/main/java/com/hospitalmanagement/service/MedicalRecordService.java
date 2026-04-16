package com.hospitalmanagement.service;

import java.time.LocalDateTime;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.hospitalmanagement.dto.ResponseStructure;
import com.hospitalmanagement.entity.Doctor;
import com.hospitalmanagement.entity.MedicalRecord;
import com.hospitalmanagement.entity.Patient;
import com.hospitalmanagement.exception.NoResourceFoundException;
import com.hospitalmanagement.repository.AppointmentRepository;
import com.hospitalmanagement.repository.DoctorRepository;
import com.hospitalmanagement.repository.MedicalRecordRepository;
import com.hospitalmanagement.repository.PatientRepository;

@Service
public class MedicalRecordService {

	@Autowired
	private MedicalRecordRepository medicalRecordRepository;

	@Autowired
	private DoctorRepository doctorRepository;

	@Autowired
	private PatientRepository patientRepository;

	@Autowired
	private AppointmentRepository appointmentRepository;

	/* --- create medical record --- */
	public ResponseEntity<ResponseStructure<MedicalRecord>> createMedicalRecord(
			 MedicalRecord medicalRecord) {

		ResponseStructure<MedicalRecord> response = new ResponseStructure<MedicalRecord>();

		/* -- doctor is present or not --- */
		Boolean doctorPresent = doctorRepository.existsByDoctorId(medicalRecord.getDoctor().getDoctorId());
		/* --- patient is present or not --- */
		Boolean patientPresent = patientRepository.existsByPatientId(medicalRecord.getPatient().getPatientId());

		/*-- appointment is completed or not ---*/
		Boolean statusCompleted = appointmentRepository.existsByDoctorAndPatientAndStatus(medicalRecord.getDoctor(),
				medicalRecord.getPatient(), com.hospitalmanagement.dto.Status.COMPLETED);

		if (!doctorPresent)
			throw new DataIntegrityViolationException("doctor not found");
		if (!patientPresent)
			throw new DataIntegrityViolationException("patient not found");
		if (!statusCompleted)
			throw new DataIntegrityViolationException("appointment status is not completed");
		
		Optional<Doctor> optDoctor =  doctorRepository.findById(medicalRecord.getDoctor().getDoctorId());
		if(optDoctor.isPresent()) {
			medicalRecord.setDoctor(optDoctor.get());
		}
		
		Optional<Patient> optPatient = patientRepository.findById(medicalRecord.getPatient().getPatientId());
		if(optPatient.isPresent()) {
			medicalRecord.setPatient(optPatient.get());
		}

		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Medical Record created succesfully in database");
		response.setData(medicalRecordRepository.save(medicalRecord));

		return new ResponseEntity<ResponseStructure<MedicalRecord>>(response, HttpStatus.CREATED);
	}

	/* --- get all medical records --- */
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getAllMedicalRecords() {

		ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<List<MedicalRecord>>();

		List<MedicalRecord> medicalRecords = medicalRecordRepository.findAll();

		if (!medicalRecords.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All medical record retrieved successfully");
			response.setData(medicalRecords);
			return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("No Medical Records found in database");
	}

	/* --- get medical record by id --- */
	public ResponseEntity<ResponseStructure<MedicalRecord>> getMedicalRecordById(Integer id) {

		ResponseStructure<MedicalRecord> response = new ResponseStructure<MedicalRecord>();

		Optional<MedicalRecord> opt = medicalRecordRepository.findById(id);

		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Medical record with id: " + id + " retrieved successfully");
			response.setData(opt.get());

			return new ResponseEntity<ResponseStructure<MedicalRecord>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("No medical record is preset with id " + id + " in database");
	}

	/* --- get medical records by patient id --- */
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordsByPatientId(Integer id) {

		ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<List<MedicalRecord>>();

		List<MedicalRecord> medicalRecords = medicalRecordRepository.getMedicalRecordsByPatientsId(id);

		if (!medicalRecords.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Medical Record by Id: " + id + " retrieved successfully");
			response.setData(medicalRecords);

			return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("Patient id is not present in database");
	}

	/* --- get medical records by visit date --- */
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordsByVisitDate(LocalDateTime visitDate) {

		ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<List<MedicalRecord>>();

		List<MedicalRecord> medicalRecords = medicalRecordRepository.getMedicalRecordByVisitDate(visitDate);
		if (!medicalRecords.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Medical records with visitDate: " + visitDate + " Retrieved successfully");
			response.setData(medicalRecords);

			return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("No medical records found on visitdate: " + visitDate);
	}

	/* get medical records by doctor id --- */
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordsByDoctorId(Integer id) {

		ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<List<MedicalRecord>>();

		List<MedicalRecord> medicalRecords = medicalRecordRepository.getMedicalRecordByDoctorId(id);

		if (!medicalRecords.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Medical records with doctor id: " + id + " retrieved successfully");
			response.setData(medicalRecords);

			return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("No medical record with doctor id is find in databse");
	}

	/* --- update medical record in database --- */
	public ResponseEntity<ResponseStructure<MedicalRecord>> updateMedicalRecord(MedicalRecord medicalRecord) {

		ResponseStructure<MedicalRecord> response = new ResponseStructure<MedicalRecord>();

		if (medicalRecord.getRecordId() == null)
			throw new DataIntegrityViolationException("Id must be passed to update a record");

		Optional<MedicalRecord> opt = medicalRecordRepository.findById(medicalRecord.getRecordId());
		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Medical record is updated in database");
			response.setData(medicalRecordRepository.save(medicalRecord));

			return new ResponseEntity<ResponseStructure<MedicalRecord>>(response, HttpStatus.CREATED);
		} else
			throw new NoResourceFoundException("Medical record is not found in database so we can't update ");
	}
}
