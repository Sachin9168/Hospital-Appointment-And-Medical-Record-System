

package com.hospitalmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.hospitalmanagement.entity.Prescription;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Integer> {

	/* --- get prescription by medical record id--- */
	@Query("Select p from Prescription p where p.medicalRecord.recordId = ?1")
	Prescription getPrescriptionByMedicalRecordId(Integer id);

	/* --- get prescription by patient id --- */
	@Query("Select m.prescription  from MedicalRecord m where m.patient.patientId=?1")
	Prescription getPrescriptionByPatientId(Integer id);

}
