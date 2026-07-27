package ng.OurChemo.services;

import ng.OurChemo.data.models.User;
import ng.OurChemo.data.repositories.UserRepository;
import ng.OurChemo.data.repositories.UserRepositoryImpl;
import ng.OurChemo.dtos.requests.RegisterUserRequests;
import ng.OurChemo.dtos.requests.UserLoginRequest;
import ng.OurChemo.dtos.responses.RegisterUserResponse;
import ng.OurChemo.dtos.responses.UserLoginResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceImplTest {

    private AuthServices authService;
    private UserRepository userRepo;

    @BeforeEach
    public void setUp() {
        authService = new AuthServiceImpl();
        userRepo = new UserRepositoryImpl();
        userRepo.clear();
    }

    @Test
    public void testToRegisterChemist() {

        RegisterUserRequests request = new RegisterUserRequests();
        request.setUsername("isaacurban0");
        request.setPassword("1234");
        request.setFullName("Isaac Urban");
        RegisterUserResponse response = authService.registerChemist(request);
        assertEquals("isaacurban0", response.getUsername());
        assertEquals("Isaac Urban", response.getFullName());
        assertEquals(1, userRepo.count());
    }

    @Test
    public void testToRegisterTwoChemistsWithSameUsernameThrowsError() {

        RegisterUserRequests request1 = new RegisterUserRequests();
        request1.setUsername("isaacurban0");
        request1.setPassword("1234");
        request1.setFullName("Isaac Urban");
        authService.registerChemist(request1);

        RegisterUserRequests request2 = new RegisterUserRequests();
        request2.setUsername("isaacurban0");
        request2.setPassword("5678");
        request2.setFullName("Another Person");

        assertThrows(IllegalArgumentException.class, () -> authService.registerChemist(request2));
        assertEquals(1, userRepo.count());
    }

    @Test
    public void testToLoginChemist() {

        RegisterUserRequests registerRequest = new RegisterUserRequests();
        registerRequest.setUsername("isaacurban0");
        registerRequest.setPassword("1234");
        registerRequest.setFullName("Isaac Urban");
        authService.registerChemist(registerRequest);

        User foundUser = userRepo.findByUsername("isaacurban0");
        assertFalse(foundUser.isLogegdIn());

        UserLoginRequest loginRequest = new UserLoginRequest();
        loginRequest.setUsername("isaacurban0");
        loginRequest.setPassword("1234");
        assertTrue(foundUser.isLogegdIn());


    }
}