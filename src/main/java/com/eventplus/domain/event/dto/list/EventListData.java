package com.eventplus.domain.event.dto.list;

import com.eventplus.domain.event.Event;
import com.eventplus.domain.event.EventStatus;

import java.time.LocalDateTime;

public record EventListData(
                            Long id,
                            String title,
                            LocalDateTime start_date,
                            LocalDateTime end_date,
                            Long organizerId,
                            Long categoryId,
                            EventStatus status,
                            Boolean active
) {
    public EventListData(Event event) {
       this(
               event.getId(),
               event.getTitle(),
               event.getStartDate(),
               event.getEndDate(),
               event.getOrganizer().getId(),
               event.getCategory().getId(),
               event.getStatus(),
               event.getActive()
       );
    }
}
