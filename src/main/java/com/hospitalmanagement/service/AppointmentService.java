package com.hospitalmanagement.service;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.hospitalmanagement.dto.AppointmentUpdateDto;
import com.hospitalmanagement.dto.AvailableDays;
import com.hospitalmanagement.dto.ResponseStructure;
import com.hospitalmanagement.entity.Appointment;
import com.hospitalmanagement.entity.Doctor;
import com.hospitalmanagement.entity.Patient;
import com.hospitalmanagement.exception.NoResourceFoundException;
import com.hospitalmanagement.repository.AppointmentRepository;
import com.hospitalmanagement.repository.DoctorRepository;
import com.hospitalmanagement.repository.PatientRepository;
import jakarta.transaction.Transactional;

@Service
public class AppointmentService {

	@Autowired
	private DoctorRepository doctorRepository;

	@Autowired
	PatientRepository patientRepository;

	@Autowired
	private AppointmentRepository appointmentRepository;

	/* --- book appointment for patient -- */
    public ResponseEntity<ResponseStructure<Appointment>> bookAppointment(Appointment appointment) {

		ResponseStructure<Appointment> response = new ResponseStructure<Appointment>();

		/* --- Checking doctor is exists in database or not --- */
		Boolean doctor = doctorRepository.existsByDoctorId(appointment.getDoctor().getDoctorId());
		/* --- Checking patient is exists in database or not --- */
		Boolean patient = patientRepository.existsByPatientId(appointment.getPatient().getPatientId());

		/* --- extracting start of the day and end of the day for patient appointment --- */
		LocalDateTime start = appointment.getAppointmentDate().toLocalDate().atStartOfDay();
		LocalDateTime end = appointment.getAppointmentDate().toLocalDate().atTime(23, 59, 59);

		/* --- Checking patients have already booked appointment for that day or not ---*/
		Boolean patientAppointmentDate = appointmentRepository
				.existsByPatientAndAppointmentDateBetween(appointment.getPatient(), start, end);

		/* -- Checking doctor have another appointment or not for that time --- */
		Boolean doctorHaveAppointment = appointmentRepository.existsByDoctorAndAppointmentDate(appointment.getDoctor(),
				appointment.getAppointmentDate());
		
		// checking doctor is available for that day or not
		DayOfWeek day = appointment.getAppointmentDate().getDayOfWeek();
		AvailableDays appointmentDate = AvailableDays.valueOf(day.name());
		
		Boolean isDoctorAvailable = doctorRepository.existsByDoctorIdAndAvailableDays(appointment.getDoctor().getDoctorId(), appointmentDate);
		
		Optional<Doctor> optDoctor =  doctorRepository.findById(appointment.getDoctor().getDoctorId());
		if(optDoctor.isPresent()) {
			appointment.setDoctor(optDoctor.get());
		}
		
		Optional<Patient> optPatient = patientRepository.findById(appointment.getPatient().getPatientId());
		if(optPatient.isPresent()) {
			appointment.setPatient(optPatient.get());
		}

		if (!doctor)
			throw new DataIntegrityViolationException(
					"Doctor with doctor id: " + appointment.getDoctor().getDoctorId() + " not found in database");
		if (!patient)
			throw new DataIntegrityViolationException(
					"Patient with patient id: " + appointment.getPatient().getPatientId() + " not found in database");
		if(!isDoctorAvailable)
			throw new DataIntegrityViolationException("Doctor is not available for particular day");
		if (patientAppointmentDate)
			throw new DataIntegrityViolationException("In a day patient can book only single appointment");
		

		if (doctorHaveAppointment)
			throw new DataIntegrityViolationException("for this time doctor have another appointment");

		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Appointment is book successfully for patient");
		response.setData(appointmentRepository.save(appointment));

		return new ResponseEntity<ResponseStructure<Appointment>>(response, HttpStatus.CREATED);
	}

	/* --- Get all appointments --- */
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAllAppointments() {
		ResponseStructure<List<Appointment>> response = new ResponseStructure<List<Appointment>>();

		List<Appointment> appointments = appointmentRepository.findAll();
		if (!appointments.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All appointments retrieved successfully");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<List<Appointment>>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("Appointments are not present in database");
	}

	/* --- Get appointment by id --- */
	public ResponseEntity<ResponseStructure<Appointment>> getAppointmentById(Integer id) {

		ResponseStructure<Appointment> response = new ResponseStructure<Appointment>();

		Optional<Appointment> opt = appointmentRepository.findById(id);
		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointment with appointment id:" + id + "retrieved successfully");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Appointment>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("Appointment id is not present in database");

	}

	/*---get appointment by date ---*/
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentsByDate(LocalDateTime date) {
		ResponseStructure<List<Appointment>> response = new ResponseStructure<List<Appointment>>();

		List<Appointment> appointments = appointmentRepository.getAppointmentsByDate(date);

		if (!appointments.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointment with appointment date " + date + " retrieved successfully");
			response.setData(appointments);
			return new ResponseEntity<ResponseStructure<List<Appointment>>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException(
					"Appointment with appointment date " + date + " is not present in database");
	}

	/* --- get appointment By Status ---- */
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentsByStatus(
			com.hospitalmanagement.dto.Status status) {
		ResponseStructure<List<Appointment>> response = new ResponseStructure<List<Appointment>>();

		List<Appointment> appointments = appointmentRepository.getAppointementsByStatus(status);
		if (!appointments.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointments with appointment status " + status + " retrieved successfully");
			response.setData(appointments);

			return new ResponseEntity<ResponseStructure<List<Appointment>>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("Appointment with status is not present in database");
	}

	/* --- update status of appointment --- */
	public ResponseEntity<ResponseStructure<Appointment>> updateStatusOfAppointment(Integer id,
			AppointmentUpdateDto appointmentUpdateDto) {

		ResponseStructure<Appointment> response = new ResponseStructure<Appointment>();

		Optional<Appointment> opt = appointmentRepository.findById(id);

		if (opt.isPresent()) {

			if (appointmentUpdateDto.getStatus() != null) {
				opt.get().setStatus(appointmentUpdateDto.getStatus());
			} else
				throw new NoResourceFoundException(" status in not intialized in database ");

			Appointment appointment = appointmentRepository.save(opt.get());
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("status in appointment id " + appointment.getAppointmentId() + " updated successfully");
			response.setData(appointment);
			return new ResponseEntity<ResponseStructure<Appointment>>(response, HttpStatus.CREATED);
		} else
			throw new NoResourceFoundException("appointment id is not present in database");
	}

	/* --- Cancel appointment of patient --- */
	public ResponseEntity<ResponseStructure<String>> cancelAppointment(Integer id) {
		ResponseStructure<String> response = new ResponseStructure<String>();

		Optional<Appointment> opt = appointmentRepository.findById(id);

		if (opt.isPresent()) {

			opt.get().setStatus(com.hospitalmanagement.dto.Status.CANCELLED);

			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Success");
			response.setData(null);

			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException(
					"Appontment Id is not present in database so that appointment cant be cancelled");
	}

	/* --- delete appointment of patient --- */
	@Transactional
	public ResponseEntity<ResponseStructure<String>> deleteAppointment(Integer id) {
		ResponseStructure<String> response = new ResponseStructure<String>();

		Optional<Appointment> opt = appointmentRepository.findById(id);

		if (opt.isPresent()) {

			appointmentRepository.delete(opt.get());
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Success");
			response.setData(null);

			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException(
					"Appontment Id is not present in database so that appointment can't be cancelled");
	} 
	
	

}
