package ng.OurChemo.data.repositories;

import ng.OurChemo.data.models.User;

import java.util.ArrayList;
import java.util.List;

public class UserRepositoryImpl implements UserRepository {

    private static int count;
    private static final List<User> users = new ArrayList<>();

    @Override
    public User save(User user) {
        if (!isNew(user)) return user;
        user.setId(++count);
        users.add(user);
        return user;
    }

    @Override
    public boolean isNew(User user) {
        for (User u : users) {
            if (u.getUserName().equals(user.getUserName())) {
                return false;
            }
        }
        return true;
    }

    @Override
    public User findByUsername(String username) {
        for (User u : users) if (u.getUserName().equals(username)) return u;
        return null;
    }

    @Override
    public User findById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    @Override
    public List<User> findAll() {
        return users;
    }

    @Override
    public void deleteById(int id) {
        User user = findById(id);
        if (user != null) {
            users.remove(user);
            count--;
        }
    }

    @Override
    public int count() {
        return count;
    }

    @Override
    public void clear(){
        users.clear();
        count = 0;
    }
}