package com.eventplus.domain.registration.validations.cancellation;

import com.eventplus.domain.registration.Registration;
import com.eventplus.domain.user.User;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(1)
@Component
public class RegistrationOwnerValidation implements RegistrationCancellationData {

    @Override
    public void validate(Registration registration, User user) {
        if (!registration.getParticipant().getId().equals(user.getId())){
            throw new SecurityException(
              "You don't have permission to cancel this registration!"
            );
        }
    }
}
