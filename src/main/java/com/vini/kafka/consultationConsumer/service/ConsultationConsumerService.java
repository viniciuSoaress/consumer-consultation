package com.vini.kafka.consultationConsumer.service;

import com.vini.kafka.consultationConsumer.domain.consultation.ConsultationDTO;
import com.vini.kafka.consultationConsumer.repository.ConsultationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsultationConsumerService {

    private final ConsultationRepository consultationRepository;
    private static final String TOPIC_NAME = "consultation-event-topic";

    @Autowired
    public ConsultationConsumerService(ConsultationRepository consultationRepository) {
        this.consultationRepository = consultationRepository;
    }

    @KafkaListener(topics = TOPIC_NAME, groupId = "consultation-01")
    public void listerConsultation(ConsultationDTO consultationDTO) {

        ConsultationDTO consultationDTO1 = new ConsultationDTO();

        consultationDTO1.setDescription(consultationDTO.getDescription());
        consultationDTO1.setHours(consultationDTO.getHours());
        consultationDTO1.setUser_id(consultationDTO.getUser_id());
        consultationDTO1.setUser_name(consultationDTO.getUser_name());
        consultationDTO1.setUser_email(consultationDTO.getUser_email());


        this.consultationRepository.save(consultationDTO1);

        System.out.println("consultas encontradas: " + consultationDTO.getId());
    }
}
