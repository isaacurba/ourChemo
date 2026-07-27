package ng.OurChemo.services;

import ng.OurChemo.dtos.requests.RegisterUserRequests;
import ng.OurChemo.dtos.responses.RegisterUserResponse;
import ng.OurChemo.dtos.responses.UserLoginResponse;

public interface AuthServices {
    RegisterUserResponse registerChemist(RegisterUserRequests registerUserRequests);
    UserLoginResponse login(RegisterUserRequests registerUserRequests);
}