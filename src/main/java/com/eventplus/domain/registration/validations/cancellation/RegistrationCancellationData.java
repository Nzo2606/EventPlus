package com.eventplus.domain.registration.validations.cancellation;

import com.eventplus.domain.registration.Registration;
import com.eventplus.domain.user.User;

public interface RegistrationCancellationData {
    void validate(Registration registration, User user);
}
