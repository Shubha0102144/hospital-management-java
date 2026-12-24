package com.hospital.management.doctor.dto;

import java.util.List;
import com.hospital.management.patient.dto.PatientAppointmentResponse;

public record DoctorAppointmentResponse(
                List<PatientAppointmentResponse> patient) {
}
