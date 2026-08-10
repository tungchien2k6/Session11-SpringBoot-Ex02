package com.ra.session11_ex02.service;

import com.ra.session11_ex02.model.entity.Patient;
import com.ra.session11_ex02.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public Patient findById(Long id) {
        log.trace("Bắt đầu tìm kiếm bệnh nhân với id: {}", id);
        Patient patient = patientRepository.findById(id).orElse(null);
        log.trace("Kết quả tìm kiếm: {}", patient);
        return patient;
    }
}
