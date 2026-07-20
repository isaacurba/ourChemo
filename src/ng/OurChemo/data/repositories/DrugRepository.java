package ng.OurChemo.data.repositories;

import ng.OurChemo.data.models.Drug;

public interface DrugRepository {
    Drug save(Drug drug);
    void deleteById(int id);
    void delete(Drug drug);
    void deleteAll();
    long count();
    Drug findById(int id);
    boolean existsById(int id);
}
