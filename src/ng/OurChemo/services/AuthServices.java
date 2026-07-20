package ng.OurChemo.services;

import ng.OurChemo.dtos.requests.RegisterUserRequests;
import ng.OurChemo.dtos.responses.RegisterUSerResponse;

public interface AuthServices {
    RegisterUSerResponse registerChemist(RegisterUserRequests registerUserRequests);
}
