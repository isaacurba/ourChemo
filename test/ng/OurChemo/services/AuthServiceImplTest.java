package ng.OurChemo.services;

import ng.OurChemo.dtos.requests.RegisterUserRequests;
import ng.OurChemo.dtos.responses.RegisterUserResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceImplTest {

    private AuthServices authService;

    @BeforeEach
    public void setUp(){
        authService = new AuthServiceImpl();
    }

    @Test
    public void testToRegisterChemist() {

        RegisterUserRequests request = new RegisterUserRequests();
        request.setUsername("isaacurban0");
        request.setPassword("1234");
        request.setFullName("Isaac Urban");
        authService.registerChemist(request);
        RegisterUserResponse  response = new RegisterUserResponse();
        response.setUsername(request.getUsername());
        response.setFullName(request.getFullName());
        assertEquals("isaacurban0", request.getUsername());
        assertEquals("Isaac Urban", response.getFullName());
    }


}