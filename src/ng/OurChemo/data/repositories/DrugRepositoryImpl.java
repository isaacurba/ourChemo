package ng.OurChemo.data.repositories;

import ng.OurChemo.data.models.Drug;

import java.util.ArrayList;
import java.util.List;

public class DrugRepositoryImpl implements DrugRepository {

    private int count;
    private final List<Drug> drugs = new ArrayList<>();

    @Override
    public Drug save(Drug drug) {
        if (isNew(drug)) saveNewDrug(drug);
        else updateDrug(drug);
        return drug;
    }

    private void saveNewDrug(Drug drug) {
        drug.setId(++count);
        drugs.add(drug);
    }

    private void updateDrug(Drug drug) {
        for (int i = 0; i < drugs.size(); i++) {
            if (drugs.get(i).getId() == drug.getId()) drugs.set(i, drug);
            return;
        }
    }

    private boolean isNew(Drug drug) {
        return drug.getId() == 0;
    }

    @Override
    public long count() {
        return drugs.size();
    }

    @Override
    public Drug findById(int id) {
        for (Drug drug : drugs) {
            if (drug.getId() == id) {
                return drug;
            }
        }
        return null;
    }

    @Override
    public void deleteById(int id) {
        Drug drug = findById(id);
        if (drug != null) {
            delete(drug);
        }
    }

    @Override
    public void delete(Drug drug) {
        drugs.remove(drug);
    }

    @Override
    public void deleteAll() {
        drugs.clear();
    }

    @Override
    public boolean existsById(int id) {
        return findById(id) != null;
    }
}