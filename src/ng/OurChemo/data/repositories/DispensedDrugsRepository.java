package ng.OurChemo.data.repositories;

import ng.OurChemo.data.models.DispensedDrugs;

import java.util.List;

public interface DispensedDrugsRepository {

    DispensedDrugs save(DispensedDrugs drug);
    DispensedDrugs findById(int id);
    List<DispensedDrugs> findAll();
    void deleteById(int id);
    void delete(DispensedDrugs drug);
    void deleteAll();
    boolean existsById(int id);
    long count();

}