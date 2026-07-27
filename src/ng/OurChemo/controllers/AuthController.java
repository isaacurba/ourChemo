package ng.OurChemo.controllers;

import ng.OurChemo.dtos.requests.RegisterUserRequests;
import ng.OurChemo.dtos.responses.RegisterUserResponse;
import ng.OurChemo.dtos.responses.UserLoginResponse;
import ng.OurChemo.services.AuthServiceImpl;
import ng.OurChemo.services.AuthServices;

public class AuthController {
    AuthServices authServices = new AuthServiceImpl();

    public RegisterUserResponse mapToUserResponse(RegisterUserRequests request) {
        return authServices.registerChemist(request);
    }

    public UserLoginResponse login(RegisterUserRequests registerUserRequests) {
        return authServices.login(registerUserRequests);
    }
}
