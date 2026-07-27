package ng.OurChemo.services;

import ng.OurChemo.data.models.User;
import ng.OurChemo.data.repositories.UserRepository;
import ng.OurChemo.data.repositories.UserRepositoryImpl;
import ng.OurChemo.dtos.requests.RegisterUserRequests;
import ng.OurChemo.dtos.responses.RegisterUserResponse;
import ng.OurChemo.dtos.responses.UserLoginResponse;
import ng.OurChemo.utils.Mapper;

public class AuthServiceImpl implements AuthServices {

    private UserRepository userRepository = new UserRepositoryImpl();

    @Override
    public RegisterUserResponse registerChemist(RegisterUserRequests request) {
        request.setUsername(request.getUsername().toLowerCase());
        if(userRepository.findByUsername(request.getUsername()) != null){
            throw new IllegalArgumentException("Username already exists");
        }
        User user = Mapper.mapUserToUser(request);
        userRepository.save(user);
        return Mapper.mapToUserResponse(user);
    }

    @Override
    public UserLoginResponse login(RegisterUserRequests request) {
        User user = validateIsLoggedIn(request.getUsername(), request.getPassword());
        userRepository.save(user);
        user.setIsLogegdIn(true);

        UserLoginResponse loginResponse = new UserLoginResponse();
        loginResponse.setUsername(request.getUsername());
        loginResponse.setResponse(String.format("User %s Login successful !!", loginResponse.getUsername()));
        return loginResponse;
    }

    private User validateIsLoggedIn(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user == null) throw new IllegalArgumentException("Username not found");
        if (!user.getPassword().equals(password)) throw new IllegalArgumentException("Invalid password");
        return user;
    }
}
