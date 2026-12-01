package com.eventplus.domain.registration.dto;

import com.eventplus.domain.event.dto.detail.EventOccurrenceDetailData;
import com.eventplus.domain.registration.Registration;
import com.eventplus.domain.registration.enums.RegistrationStatus;
import com.eventplus.domain.registration.occurrence.RegistrationOccurrence;

import java.time.LocalDateTime;
import java.util.List;

public record RegistrationDetailData(
                                    Long id,

                                    Long eventId,

                                    Long participantId,

                                    LocalDateTime registration_date,

                                    RegistrationStatus status,

                                    List<RegistrationOccurrenceDetailData> occurrences

) {
    public RegistrationDetailData(Registration registration) {
        this(
                registration.getId(),
                registration.getEvent().getId(),
                registration.getParticipant().getId(),
                registration.getRegistrationDate(),
                registration.getStatus(),
                registration.getRegistrationOccurrences().stream()
                        .map(o -> new RegistrationOccurrenceDetailData(
                                o.getId(),
                                o.getOccurrence().getId(),
                                o.getOccurrence().getStartDateTime(),
                                o.getOccurrence().getEndDateTime(),
                                null
                        ))
                        .toList()
        );
    }
}
