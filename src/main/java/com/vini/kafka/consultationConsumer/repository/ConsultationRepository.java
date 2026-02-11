package com.vini.kafka.consultationConsumer.repository;

import com.vini.kafka.consultationConsumer.domain.consultation.ConsultationDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ConsultationRepository extends JpaRepository<ConsultationDTO, UUID> {
}
