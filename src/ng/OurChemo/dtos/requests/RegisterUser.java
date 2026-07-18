package ng.OurChemo.dtos.requests;

import ng.OurChemo.data.models.User;
import ng.OurChemo.data.repositories.UserRepository;

import java.util.List;

public class RegisterUser implements UserRepository {


    @Override
    public User save(User user) {
        return null;
    }

    @Override
    public boolean isNew(User user) {
        return false;
    }

    @Override
    public User findById(int id) {
        return null;
    }

    @Override
    public List<User> findAll() {
        return List.of();
    }

    @Override
    public void deleteById(int id) {

    }

    @Override
    public boolean existsById(int id) {
        return false;
    }

    @Override
    public int count() {
        return 0;
    }
}
