package com.hospitalmanagement.dto;

import java.time.LocalDateTime;

public class AppointmentUpdateDto {

	private Status status;
	private LocalDateTime appointmentDate;

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public LocalDateTime getAppointmentDate() {
		return appointmentDate;
	}

	public void setAppointmentDate(LocalDateTime appointmentDate) {
		this.appointmentDate = appointmentDate;
	}

}
