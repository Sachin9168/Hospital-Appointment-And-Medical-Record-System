package com.hospitalmanagement.repository;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.hospitalmanagement.entity.MedicalRecord;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Integer> {

	/*--- check medical record by id --*/
	Boolean existsByRecordId(Integer id);

	/* --- get medical record by patient id --- */
	@Query("Select m from MedicalRecord m where m.patient.patientId=?1")
	List<MedicalRecord> getMedicalRecordsByPatientsId(Integer id);

	/* --- get medical record by visit date --- */
	@Query("Select m from MedicalRecord m where m.visitDate=?1")
	List<MedicalRecord> getMedicalRecordByVisitDate(LocalDateTime visitdate);

	/* --- get medical record by doctor id --- */
	@Query("Select d.medicalRecords from Doctor d where d.doctorId=?1")
	List<MedicalRecord> getMedicalRecordByDoctorId(Integer id);

}
