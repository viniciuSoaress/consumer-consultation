package com.vini.kafka.consultationConsumer.domain.consultation;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "consultation")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ConsultationDTO {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private Timestamp hours;
    private String description;
    private UUID user_id;
    private String user_name;
    private String user_email;

}
