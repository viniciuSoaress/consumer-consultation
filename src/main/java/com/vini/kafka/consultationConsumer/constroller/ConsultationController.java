package com.vini.kafka.consultationConsumer.constroller;

import com.vini.kafka.consultationConsumer.domain.consultation.ConsultationDTO;
import com.vini.kafka.consultationConsumer.service.ConsultationConsumerService;
import com.vini.kafka.consultationConsumer.service.ConsultationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/consultation/consult")
public class ConsultationController {

    private final ConsultationService consultationService;

    @Autowired
    public ConsultationController(
            ConsultationService consultationService
    ){
        this.consultationService = consultationService;
    }

    @GetMapping
    public ResponseEntity<Page<ConsultationDTO>> getAll(
            @RequestParam(defaultValue = "0" ) int page,
            @RequestParam(defaultValue = "5") int size
    ){
        return ResponseEntity.ok(this.consultationService.getAllConsultation(page, size));
    }
}
