package ng.OurChemo.utils;

import ng.OurChemo.data.models.User;
import ng.OurChemo.dtos.requests.RegisterUserRequests;

public class Mapper {

    public static User mapUserToUser(RegisterUserRequests request) {
        User user = new User();
        user.setFullName(request.getFullName());
        user.setPassword(request.getPassword());
        user.setUserName(request.getUsername());
        return user;
    }
}
