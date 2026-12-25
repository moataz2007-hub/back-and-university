package com.moatazuniversity.moataz_university_backend.student.registration.websocket;

import com.moatazuniversity.moataz_university_backend.repositories.SectionRepository;
import com.moatazuniversity.moataz_university_backend.entities.Section;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.event.TransactionPhase;

@Component
public class SectionSeatsWebSocketListener {

    private final SimpMessagingTemplate messagingTemplate;
    private final SectionRepository sectionRepository;

    public SectionSeatsWebSocketListener(
            SimpMessagingTemplate messagingTemplate,
            SectionRepository sectionRepository) {
        this.messagingTemplate = messagingTemplate;
        this.sectionRepository = sectionRepository;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleSectionSeatsChanged(SectionSeatsChangedEvent event) {

        Section section = sectionRepository.findById(event.sectionId())
                .orElseThrow(() -> new RuntimeException("Section not found"));

        Integer availableSeats = null;

        if (section.getCapacity() != null) {
            availableSeats = section.getCapacity() - section.getEnrolledCount();
        }
        SectionSeatsUpdateDTO update = new SectionSeatsUpdateDTO(
                section.getId(),
                section.getCapacity(),
                section.getEnrolledCount(),
                availableSeats
        );
        System.out.println("WebSocket update sent: " + update);
        messagingTemplate.convertAndSend(
                "/topic/sections/" + event.sectionId(),
                update
        );

    }
}