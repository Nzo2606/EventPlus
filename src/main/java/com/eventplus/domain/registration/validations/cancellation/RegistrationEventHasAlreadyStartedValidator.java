package com.eventplus.domain.registration.validations.cancellation;

import com.eventplus.domain.event.EventStatus;
import com.eventplus.domain.registration.Registration;
import com.eventplus.domain.user.User;

public class RegistrationEventHasAlreadyStartedValidator implements RegistrationCancellationData{
    @Override
    public void validate(Registration registration, User user) {

        if (registration.getEvent().getStatus().equals(EventStatus.IN_PROGRESS)){
            throw new IllegalStateException(
                    "You can not cancel a registration after the event start."
            );
        }
    }
}
