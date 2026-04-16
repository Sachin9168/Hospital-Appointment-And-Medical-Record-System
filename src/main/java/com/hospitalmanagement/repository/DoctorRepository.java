package com.hospitalmanagement.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.hospitalmanagement.dto.AvailableDays;
import com.hospitalmanagement.entity.Doctor;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Integer> {

	/* -- check doctor by id  ---*/
	Boolean existsByDoctorId(Integer id);
	
	/* --- checking doctor is available for that day or not --- */
	Boolean existsByDoctorIdAndAvailableDays(Integer doctorId, AvailableDays day);

	/* --- get All doctors present in Department ---*/
	@Query("Select d.doctors from Department d where d.departmentId=?1")
	List<Doctor> getDoctorsByDepartment(Integer id);

	/*---  get Doctors By specialization ---*/
	@Query("Select d from Doctor d where d.specialization=?1")
	List<Doctor> getDoctorsBySpecialization(String specialization);

	/*--- get Doctor By Appointment ---*/
	@Query("Select a.doctor from Appointment a where a.appointmentId=?1")
	Doctor getDoctorByAppointment(Integer id);

	/* --  getDoctor By patient ---*/
	@Query("Select a.doctor from Appointment a where a.patient.patientId=?1")
	List<Doctor> getDoctorByPatient(Integer patient_Id);

	/* ---  get doctor by available days  --*/
	@Query("Select d from Doctor d join d.availableDays day where day=?1")
	List<Doctor> getdoctorByAvailableDays(AvailableDays availableDays);
}
