package ng.OurChemo.services;

import ng.OurChemo.data.models.User;
import ng.OurChemo.data.repositories.UserRepository;
import ng.OurChemo.data.repositories.UserRepositoryImpl;
import ng.OurChemo.dtos.requests.RegisterUserRequests;
import ng.OurChemo.dtos.responses.RegisterUserResponse;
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
}
