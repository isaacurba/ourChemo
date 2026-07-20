package ng.OurChemo.services;

import ng.OurChemo.dtos.requests.RegisterUserRequests;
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
    void testUserCanRegister() {

        RegisterUserRequests request = new RegisterUserRequests();
        request.setUsername("isaacurban0");
        request.setPassword("1234");
        request.setFullName("Isaac Urban");

        authService.registerChemist(request);

    }

}