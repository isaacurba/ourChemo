package ng.OurChemo.data.repositories;

import ng.OurChemo.data.models.Drug;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DrugRepositoryImplTest {

    private Drug drug;
    private DrugRepository drugRepository;

    @BeforeEach
    public void setUp() {
        drug = new Drug();
        drugRepository = new DrugRepositoryImpl();
    }

    @Test
    public void testToSaveDrug(){
        drug.setPrice(2000);
        drug.setName("paracetamol");
        drug.setBrand("Emzor");
        drugRepository.save(drug);
        assertEquals(1, drugRepository.count());
    }

    @Test
    public void testToSaveTwoDrugs() {
        Drug drug1 = new Drug();
        drug1.setName("Paracetamol");
        drug1.setBrand("Emzor");
        drug1.setPrice(2000);

        Drug drug2 = new Drug();
        drug2.setName("Amoxicillin");
        drug2.setBrand("Swiss");
        drug2.setPrice(3500);

        drugRepository.save(drug1);
        drugRepository.save(drug2);

        assertEquals(2, drugRepository.count());
    }

    @Test
    public void testFindDrugById() {
        drug.setName("Paracetamol");
        drug.setBrand("Emzor");
        drug.setPrice(2000);

        drugRepository.save(drug);

        Drug found = drugRepository.findById(1);

        assertNotNull(found);
        assertEquals("Paracetamol", found.getName());
    }

    @Test
    public void testDeleteDrug() {
        drug.setName("Paracetamol");
        drug.setBrand("Emzor");
        drug.setPrice(2000);

        drugRepository.save(drug);

        drugRepository.delete(drug);

        assertEquals(0, drugRepository.count());
    }

    @Test
    public void testDeleteAllDrugs() {
        Drug drug1 = new Drug();
        drug1.setName("Paracetamol");

        Drug drug2 = new Drug();
        drug2.setName("Amoxicillin");

        drugRepository.save(drug1);
        drugRepository.save(drug2);

        drugRepository.deleteAll();

        assertEquals(0, drugRepository.count());
    }

    @Test
    public void testDrugExistsById() {
        drug.setName("Paracetamol");
        drug.setBrand("Emzor");
        drug.setPrice(2000);

        drugRepository.save(drug);

        assertTrue(drugRepository.existsById(1));
    }

    @Test
    public void testDrugDoesNotExistById() {
        assertFalse(drugRepository.existsById(1));
    }

    @Test
    public void testUpdateDrug() {
        drug.setName("Paracetamol");
        drug.setBrand("Emzor");
        drug.setPrice(2000);

        drugRepository.save(drug);

        drug.setPrice(3000);

        drugRepository.save(drug);

        Drug found = drugRepository.findById(1);

        assertEquals(3000, found.getPrice());
        assertEquals(1, drugRepository.count());
    }

    @Test
    public void testFindDrugThatDoesNotExist() {
        Drug found = drugRepository.findById(10);

        assertNull(found);
    }

    @Test
    public void testDeleteDrugById() {
        drug.setName("Paracetamol");
        drug.setBrand("Emzor");
        drug.setPrice(2000);

        drugRepository.save(drug);

        drugRepository.deleteById(1);

        assertEquals(0, drugRepository.count());
    }













}