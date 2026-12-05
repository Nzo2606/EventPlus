package com.eventplus.domain.registration.validations.cancellation;

import com.eventplus.domain.registration.Registration;
import com.eventplus.domain.registration.enums.RegistrationStatus;
import com.eventplus.domain.user.User;
import org.springframework.stereotype.Component;

@Component
public class RegistrationAlreadyCancelledValidator implements RegistrationCancellationData {
    @Override
    public void validate(Registration registration, User user) {

        if (registration.getStatus().equals(RegistrationStatus.CANCELLED)){
            throw new IllegalStateException(
                    "This registration has already been cancelled!"
            );
        }
    }
}
