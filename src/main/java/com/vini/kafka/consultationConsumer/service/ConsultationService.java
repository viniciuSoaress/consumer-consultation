package com.vini.kafka.consultationConsumer.service;

import com.vini.kafka.consultationConsumer.domain.consultation.ConsultationDTO;
import com.vini.kafka.consultationConsumer.repository.ConsultationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ConsultationService {

    private final ConsultationRepository consultationRepository;


    @Autowired
    public ConsultationService(
            ConsultationRepository consultationRepository
    ){
        this.consultationRepository = consultationRepository;
    }

    public Page<ConsultationDTO> getAllConsultation(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<ConsultationDTO> dtoPage = this.consultationRepository.findAll(pageable);

        return dtoPage;
    }
}
