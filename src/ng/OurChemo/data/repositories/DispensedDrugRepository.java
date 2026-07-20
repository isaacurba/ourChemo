package ng.OurChemo.data.repositories;

import ng.OurChemo.data.models.User;

import java.util.List;

public interface DispensedDrugRepository {
    User save(User user);

    boolean isNew(User user);

    User findById(int id);

    List<User> findAll();

    void deleteById(int id);

    boolean existsById(int id);

    int count();
}
