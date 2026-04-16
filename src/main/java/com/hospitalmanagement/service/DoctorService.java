package com.hospitalmanagement.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.hospitalmanagement.dto.AvailableDays;
import com.hospitalmanagement.dto.ResponseStructure;
import com.hospitalmanagement.entity.Department;
import com.hospitalmanagement.entity.Doctor;
import com.hospitalmanagement.exception.NoResourceFoundException;
import com.hospitalmanagement.repository.DepartmentRepository;
import com.hospitalmanagement.repository.DoctorRepository;

@Service
public class DoctorService {

	@Autowired
	DepartmentRepository departmentRepository;

	@Autowired
	private DoctorRepository doctorRepository;

	/* ---Save doctor record --- */
	public ResponseEntity<ResponseStructure<Doctor>> saveDoctor(Doctor doctor) {

		ResponseStructure<Doctor> response = new ResponseStructure<Doctor>();

		Optional<Department> department = departmentRepository.findById(doctor.getDepartment().getDepartmentId());
		if (department.isPresent()) {
			doctor.setDepartment(department.get());
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Doctor records saved successfuly");
			response.setData(doctorRepository.save(doctor));

			return new ResponseEntity<ResponseStructure<Doctor>>(response, HttpStatus.CREATED);
		} else
			throw new NoResourceFoundException("Department with department id: "
					+ doctor.getDepartment().getDepartmentId() + " not found in database");
	}

	/*--- get all doctor records   ---*/
	public ResponseEntity<ResponseStructure<List<Doctor>>> getAllDoctor() {

		ResponseStructure<List<Doctor>> response = new ResponseStructure<List<Doctor>>();

		List<Doctor> doctors = doctorRepository.findAll();

		if (doctors.isEmpty())
			throw new NoResourceFoundException("No doctor found in database");
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All doctors data retrieved successfully");
		response.setData(doctors);

		return new ResponseEntity<ResponseStructure<List<Doctor>>>(response, HttpStatus.OK);
	}

	/* --- get doctor by doctor id --- */
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorByDocterId(Integer id) {

		ResponseStructure<Doctor> response = new ResponseStructure<Doctor>();
		Optional<Doctor> opt = doctorRepository.findById(id);

		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor record with doctor id: " + id + " retrieved successfully");
			response.setData(opt.get());

			return new ResponseEntity<ResponseStructure<Doctor>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("Doctor with doctor id: " + id + " is not present in database");

	}

	/* --- update doctor record present in database --- */
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctor(Doctor doctor) {

		ResponseStructure<Doctor> response = new ResponseStructure<Doctor>();

		if (doctor.getDoctorId() == null)
			throw new DataIntegrityViolationException("Doctor id must be passed to update a record");

		Optional<Doctor> opt = doctorRepository.findById(doctor.getDoctorId());
		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("doctor with doctor id: " + doctor.getDoctorId() + " updated successfully");
			response.setData(doctorRepository.save(doctor));

			return new ResponseEntity<ResponseStructure<Doctor>>(response, HttpStatus.CREATED);
		} else
			throw new NoResourceFoundException("Doctor id is not present in database so can't updat the record");
	}

	/* ---delete doctor by doctorid --- */
	public ResponseEntity<ResponseStructure<String>> deleteDoctor(Integer id) {

		ResponseStructure<String> response = new ResponseStructure<String>();

		Optional<Doctor> opt = doctorRepository.findById(id);
		if (opt.isPresent()) {
			doctorRepository.delete(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("doctor with doctorId: " + id + " deleted successfully");
			response.setData(null);

			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		} else
			throw new NoResourceFoundException("Doctor id is not present in database so doctor can't be deleted");
	}

	/*---- Get Doctors By DepartmentId---*/
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorsByDeptId(Integer id) {

		ResponseStructure<List<Doctor>> response = new ResponseStructure<List<Doctor>>();

		List<Doctor> doctors = doctorRepository.getDoctorsByDepartment(id);

		if (doctors.isEmpty())
			throw new NoResourceFoundException("Doctors is empty");

		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Doctor with departmentId: " + id + " retrived successfully");
		response.setData(doctors);

		return new ResponseEntity<ResponseStructure<List<Doctor>>>(response, HttpStatus.OK);
	}

	/*--- Get doctors by Specialization---*/
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorsBySpecialization(String specialization) {

		ResponseStructure<List<Doctor>> response = new ResponseStructure<List<Doctor>>();

		List<Doctor> doctors = doctorRepository.getDoctorsBySpecialization(specialization);

		if (doctors.isEmpty())
			throw new NoResourceFoundException("No record found with specialization: " + specialization);
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Doctors with specialization: " + specialization + " retrived successfully");
		response.setData(doctors);

		return new ResponseEntity<ResponseStructure<List<Doctor>>>(response, HttpStatus.OK);
	}

	/* Get doctor by appointment id --- */
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorByAppointmentId(Integer id) {

		ResponseStructure<Doctor> response = new ResponseStructure<Doctor>();

		Doctor doctor = doctorRepository.getDoctorByAppointment(id);

		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Doctor with appointment id: " + id + " retrieved successfully");
		response.setData(doctor);

		return new ResponseEntity<ResponseStructure<Doctor>>(response, HttpStatus.OK);
	}

	/* --- Get Doctors By patient id --- */
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorsByPatientId(Integer id) {

		ResponseStructure<List<Doctor>> response = new ResponseStructure<List<Doctor>>();

		List<Doctor> doctors = doctorRepository.getDoctorByPatient(id);

		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Doctors with patient id: " + id + " retrieved successfully");
		response.setData(doctors);

		return new ResponseEntity<ResponseStructure<List<Doctor>>>(response, HttpStatus.OK);
	}
	
    /* --- get doctor by available days ---*/
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorsByAvailableDays(AvailableDays availableDays) {

		ResponseStructure<List<Doctor>> response = new ResponseStructure<List<Doctor>>();

		List<Doctor> doctors = doctorRepository.getdoctorByAvailableDays(availableDays);

		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Doctors with available days: " + availableDays + " retrived succesfully");
		response.setData(doctors);

		return new ResponseEntity<ResponseStructure<List<Doctor>>>(response, HttpStatus.OK);
	}

}
