package com.eventplus.domain.registration.validations.creation;

import com.eventplus.domain.registration.Registration;
import com.eventplus.domain.registration.dto.RegistrationCreateData;
import jakarta.xml.bind.ValidationException;

public interface RegistrationCreationData {

    void validate (RegistrationCreateData data, Registration registration) throws ValidationException;
}
