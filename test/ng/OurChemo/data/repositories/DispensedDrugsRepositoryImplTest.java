package ng.OurChemo.data.repositories;

import ng.OurChemo.data.models.DispensedDrugs;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DispensedDrugsRepositoryImplTest {

    private DispensedDrugs dispensedDrug;
    private DispensedDrugsRepository repository;

    @BeforeEach
    public void setUp() {
        repository = new DispensedDrugsRepositoryImpl();
        dispensedDrug = new DispensedDrugs();
    }

    @Test
    public void testToSaveDispensedDrugs() {
        repository.save(dispensedDrug);

        assertEquals(1, repository.count());
    }

    @Test
    public void testToSaveTwoDispensedDrugs() {
        DispensedDrugs drug1 = new DispensedDrugs();
        DispensedDrugs drug2 = new DispensedDrugs();

        repository.save(drug1);
        repository.save(drug2);

        assertEquals(2, repository.count());
    }

    @Test
    public void testFindDispensedDrugsById() {
        repository.save(dispensedDrug);

        DispensedDrugs found = repository.findById(1);

        assertNotNull(found);
        assertEquals(1, found.getId());
    }

    @Test
    public void testExistsById() {
        repository.save(dispensedDrug);

        assertTrue(repository.existsById(1));
    }

    @Test
    public void testDeleteById() {
        repository.save(dispensedDrug);

        repository.deleteById(1);

        assertEquals(0, repository.count());
    }

    @Test
    public void testDeleteAll() {
        repository.save(new DispensedDrugs());
        repository.save(new DispensedDrugs());

        repository.deleteAll();

        assertEquals(0, repository.count());
    }

    @Test
    public void testFindAll() {
        repository.save(new DispensedDrugs());
        repository.save(new DispensedDrugs());

        assertEquals(2, repository.findAll().size());
    }
}