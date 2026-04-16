package com.hospitalmanagement.entity;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.hospitalmanagement.dto.AvailableDays;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Doctor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer doctorId;
	private String doctoreName;
	private String specialization;
	@ElementCollection
	@Enumerated(EnumType.STRING)
	private List<AvailableDays> availableDays;

	@JoinColumn
	@ManyToOne
	private Department department;

	@JsonIgnore
	@OneToMany(mappedBy = "doctor")
	private List<Appointment> appointments;

	@JsonIgnore
	@OneToMany(mappedBy = "doctor")
	private List<MedicalRecord> medicalRecords;

	public Integer getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(Integer doctorId) {
		this.doctorId = doctorId;
	}

	public String getDoctoreName() {
		return doctoreName;
	}

	public void setDoctoreName(String doctoreName) {
		this.doctoreName = doctoreName;
	}

	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public List<Appointment> getAppointments() {
		return appointments;
	}

	public void setAppointments(List<Appointment> appointments) {
		this.appointments = appointments;
	}

	public List<MedicalRecord> getMedicalRecords() {
		return medicalRecords;
	}

	public void setMedicalRecords(List<MedicalRecord> medicalRecords) {
		this.medicalRecords = medicalRecords;
	}

	public List<AvailableDays> getAvailableDays() {
		return availableDays;
	}

	public void setAvailableDays(List<AvailableDays> availableDays) {
		this.availableDays = availableDays;
	}

}
