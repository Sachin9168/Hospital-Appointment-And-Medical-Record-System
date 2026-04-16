package com.hospitalmanagement.controller;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hospitalmanagement.dto.AppointmentUpdateDto;
import com.hospitalmanagement.dto.ResponseStructure;
import com.hospitalmanagement.entity.Appointment;
import com.hospitalmanagement.service.AppointmentService;

@RequestMapping("/api/appointment")
@RestController
public class AppointmentController {

	@Autowired
	private AppointmentService appointmentService;

	/* --- book appointment for patient -- */
	@Transactional
	@PostMapping
	public ResponseEntity<ResponseStructure<Appointment>> bookAppointment(@RequestBody Appointment appointment) {

		return appointmentService.bookAppointment(appointment);
	}

	/* --- Get all appointments --- */
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAllAppointments() {
		return appointmentService.getAllAppointments();
	}

	/* --- Get appointment by id --- */
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Appointment>> getAppointmentById(@PathVariable Integer id) {
		return appointmentService.getAppointmentById(id);
	}

	/*---get appointment by date ---*/
	@GetMapping("/date/{date}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentByDate(@PathVariable LocalDateTime date) {
		return appointmentService.getAppointmentsByDate(date);
	}

	/* --- get appointment By Status ---- */
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentsByStatus(
			@PathVariable com.hospitalmanagement.dto.Status status) {
		return appointmentService.getAppointmentsByStatus(status);
	}

	/* --- update status of appointment --- */
	@Transactional
	@PatchMapping("/{id}")
	public ResponseEntity<ResponseStructure<Appointment>> updateStatusOfAppointment(@PathVariable Integer id,
			@RequestBody AppointmentUpdateDto appointmentUpdateDto) {
		return appointmentService.updateStatusOfAppointment(id, appointmentUpdateDto);
	}

	/* --- Cancel appointment of patient --- */
	@Transactional
	@PostMapping("/cancel/{id}")
	public ResponseEntity<ResponseStructure<String>> cancelAppointment(@PathVariable Integer id) {
		return appointmentService.cancelAppointment(id);

	}

	/* --- delete appointment of patient --- */
	@Transactional
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteAppointment(@PathVariable Integer id) {
		return appointmentService.deleteAppointment(id);
	}
}
