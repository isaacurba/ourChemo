package ng.OurChemo.data.repositories;

import ng.OurChemo.data.models.DispensedDrugs;

import java.util.ArrayList;
import java.util.List;

public class DispensedDrugsRepositoryImpl implements DispensedDrugsRepository {

    private int count;
    private final List<DispensedDrugs> dispensedDrugs = new ArrayList<>();

    @Override
    public DispensedDrugs save(DispensedDrugs drug) {
        if (isNew(drug)) {
            saveNewDrug(drug);
        } else {
            updateDrug(drug);
        }
        return drug;
    }

    private void saveNewDrug(DispensedDrugs drug) {
        drug.setId(++count);
        dispensedDrugs.add(drug);
    }

    private void updateDrug(DispensedDrugs drug) {
        deleteById(drug.getId());
        dispensedDrugs.add(drug);
    }

    private boolean isNew(DispensedDrugs drug) {
        return drug.getId() == 0;
    }

    @Override
    public DispensedDrugs findById(int id) {
        for (DispensedDrugs drug : dispensedDrugs) {
            if (drug.getId() == id) {
                return drug;
            }
        }
        return null;
    }

    @Override
    public List<DispensedDrugs> findAll() {
        return dispensedDrugs;
    }

    @Override
    public void deleteById(int id) {
        DispensedDrugs drug = findById(id);
        if (drug != null) {
            delete(drug);
        }
    }

    @Override
    public void delete(DispensedDrugs drug) {
        dispensedDrugs.remove(drug);
    }

    @Override
    public void deleteAll() {
        dispensedDrugs.clear();
    }

    @Override
    public boolean existsById(int id) {
        return findById(id) != null;
    }

    @Override
    public long count() {
        return dispensedDrugs.size();
    }
}