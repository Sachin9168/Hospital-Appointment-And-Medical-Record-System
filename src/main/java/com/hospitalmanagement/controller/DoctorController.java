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
import com.hospitalmanagement.dto.AvailableDays;
import com.hospitalmanagement.dto.ResponseStructure;
import com.hospitalmanagement.entity.Doctor;
import com.hospitalmanagement.service.DoctorService;

@RequestMapping("/api/doctor")
@RestController
public class DoctorController {

	@Autowired
	private DoctorService doctorService;

	/* ---Save doctor record --- */
	@Transactional
	@PostMapping
	public ResponseEntity<ResponseStructure<Doctor>> saveDoctor(@RequestBody Doctor doctor) {

		return doctorService.saveDoctor(doctor);
	}

	/*--- get all doctor records   ---*/
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Doctor>>> getAllDoctor() {
		return doctorService.getAllDoctor();
	}

	/* --- get doctor by doctor id --- */
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorById(@PathVariable Integer id) {

		return doctorService.getDoctorByDocterId(id);
	}

	/* --- update doctor record present in database --- */
	@Transactional
	@PutMapping
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctor(@RequestBody Doctor doctor) {
		return doctorService.updateDoctor(doctor);
	}

	/* ---delete doctor by doctorid --- */
	@Transactional
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteDoctor(@PathVariable Integer id) {

		return doctorService.deleteDoctor(id);
	}

	/*---- Get Doctors By DepartmentId---*/
	@GetMapping("department/{id}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorsByDeptId(@PathVariable Integer id) {
		return doctorService.getDoctorsByDeptId(id);
	}

	/*--- Get doctors by Specialization---*/
	@GetMapping("/specialization/{specialization}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorsBySpecialization(
			@PathVariable String specialization) {
		return doctorService.getDoctorsBySpecialization(specialization);
	}

	/* Get doctor by appointment id --- */
	@GetMapping("/appointment/{id}")
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorByAppointmentId(@PathVariable Integer id) {
		return doctorService.getDoctorByAppointmentId(id);
	}

	/* --- Get Doctors By patient id --- */
	@GetMapping("/patient/{id}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorsByPatientId(@PathVariable Integer id) {

		return doctorService.getDoctorsByPatientId(id);
	}

	/* --- get doctor by available days --- */
	@GetMapping("/availableDays/{availableDays}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorsByAvailableDays(
			@PathVariable AvailableDays availableDays) {

		return doctorService.getDoctorsByAvailableDays(availableDays);
	}

}
