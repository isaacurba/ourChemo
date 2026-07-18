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

















}