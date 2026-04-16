package com.hospitalmanagement.repository;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.hospitalmanagement.entity.Appointment;
import com.hospitalmanagement.entity.Doctor;
import com.hospitalmanagement.entity.Patient;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

	/* -- appointment is exist or not on particular day for patient--- */
	Boolean existsByPatientAndAppointmentDateBetween(Patient patient, LocalDateTime start, LocalDateTime end);

	/* -- Check doctor is available for particular time or not--- */
	Boolean existsByDoctorAndAppointmentDate(Doctor doctor, LocalDateTime appointmentDate);

	/* --- get appointment by date --- */
	@Query("Select a from Appointment a where a.appointmentDate =?1")
	List<Appointment> getAppointmentsByDate(LocalDateTime date);

	/* --- get appointment by Status --- */
	@Query("Select a from Appointment a where a.status =?1")
	List<Appointment> getAppointementsByStatus(com.hospitalmanagement.dto.Status status);

	/* -- check appointment status is completed or not --- */
	Boolean existsByDoctorAndPatientAndStatus(Doctor doctor, Patient patient, com.hospitalmanagement.dto.Status status);

}
