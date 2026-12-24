package com.hospital.management.patient.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.hospital.management.patient.model.PatientAppointmentDocument;

public interface PatientAppointmentRepository extends MongoRepository<PatientAppointmentDocument, String> {
    List<PatientAppointmentDocument> findByPatientId(String patientId);

    boolean existsByPatientId(String patientId);

    List<PatientAppointmentDocument> findByDoctorName(String doctorName);

}
