package com.eventplus.domain.participant.dto;

import com.eventplus.domain.participant.Gender;
import com.eventplus.domain.participant.Participant;
import com.eventplus.domain.registration.Registration;
import com.eventplus.domain.registration.dto.RegistrationListData;

import java.util.List;

public record ParticipantDetailData(
                                    Long id,

                                    String name,

                                    String email,

                                    String phone_number,

                                    Gender gender,

                                    String ssn,

                                    String password,

                                    Boolean active,

                                    List<RegistrationListData> registrations
) {
    public ParticipantDetailData(Participant participant) {
        this(
                participant.getId(),
                participant.getName(),
                participant.getEmail(),
                participant.getPhone_number(),
                participant.getGender(),
                participant.getSsn(),
                participant.getPassword(),
                participant.getActive(),
                participant.getRegistrations().stream()
                    .map(r -> new RegistrationListData(
                        r.getId(),
                        r.getEvent().getId(),
                        r.getParticipant().getId(),
                        r.getRegistrationDate(),
                        r.getStatus()
                        ))
                        .toList()
        );
    }
}
