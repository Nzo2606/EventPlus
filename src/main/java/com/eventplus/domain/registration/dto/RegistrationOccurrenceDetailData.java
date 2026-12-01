package com.eventplus.domain.registration.dto;

import java.time.LocalDateTime;

public record RegistrationOccurrenceDetailData(
                                                Long registrationOccurrenceId,
                                                Long occurrenceId,
                                                LocalDateTime startDateTime,
                                                LocalDateTime endDateTime,
                                                Boolean attendance
) {
}
