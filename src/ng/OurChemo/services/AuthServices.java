package ng.OurChemo.services;

import ng.OurChemo.dtos.requests.RegisterUserRequests;
import ng.OurChemo.dtos.responses.RegisterUserResponse;

public interface AuthServices {
    RegisterUserResponse registerChemist(RegisterUserRequests registerUserRequests);
}
