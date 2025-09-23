package fr.tiogars.architecture.select.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.repository.CrudRepository;
import org.springframework.lang.NonNull;

import fr.tiogars.architecture.select.models.AbstractSelectOption;
import fr.tiogars.architecture.select.models.SelectRequest;
import fr.tiogars.architecture.select.models.SelectResponse;

/**
 * Unit tests for AbstractSelectService.
 */
public class AbstractSelectServiceTest {

    // Dummy entity, model, and select option for testing
    static class DummyEntity {
        Long id;
        String code;
        String name;

        DummyEntity(Long id, String code, String name) {
            this.id = id;
            this.code = code;
            this.name = name;
        }
    }

    static class DummyModel {
        Long id;
        String code;
        String label;

        DummyModel(Long id, String code, String label) {
            this.id = id;
            this.code = code;
            this.label = label;
        }
    }

    static class DummySelectOption extends AbstractSelectOption {
        String code;
        String label;

        DummySelectOption(String code, String label) {
            this.code = code;
            this.label = label;
        }

        @Override
        public String getCode() {
            return code;
        }

        @Override
        public String getLabel() {
            return label;
        }
    }

    interface DummyRepository extends CrudRepository<DummyEntity, Long> {
    }

    // Concrete test implementation
    static class DummySelectService
            extends AbstractSelectService<DummyEntity, DummyModel, DummySelectOption, DummyRepository> {
        DummySelectService(DummyRepository repo) {
            super(repo);
        }

        @Override
        public DummyModel toModel(DummyEntity entity) {
            return new DummyModel(entity.id, entity.code, entity.name);
        }

        @Override
        public DummySelectOption toSelectOptions(DummyModel model) {
            return new DummySelectOption(model.code, model.label);
        }

        @Override
        protected Iterable<DummyEntity> findAll() {
            return repository.findAll();
        }

        @Override
        protected Iterable<DummyEntity> findByCode(String code) {
            // For test, just call a method on repo (simulate)
            return Collections.singletonList(new DummyEntity(2L, code, "ByCode"));
        }

        @Override
        protected Iterable<DummyEntity> findBy(String searchString) {
            return Collections.singletonList(new DummyEntity(3L, "search", searchString));
        }
    }

    DummyRepository repo;
    DummySelectService service;

    /**
     * Default constructor
     */
    public AbstractSelectServiceTest() {
        // No initialization needed here
    }

    // Implémentation concrète configurable pour DummyRepository
    static class DummyRepositoryImpl implements DummyRepository {
        List<DummyEntity> findAllResult = Collections.emptyList();
        List<DummyEntity> findAllByIdResult = Collections.emptyList();

        public void setFindAllResult(List<DummyEntity> result) {
            this.findAllResult = result;
        }

        public void setFindAllByIdResult(List<DummyEntity> result) {
            this.findAllByIdResult = result;
        }

        @Override
        public <S extends DummyEntity> S save(@NonNull S entity) {
            return entity;
        }

        @Override
        public <S extends DummyEntity> Iterable<S> saveAll(@NonNull Iterable<S> entities) {
            return entities;
        }

        @Override
        public java.util.Optional<DummyEntity> findById(@NonNull Long aLong) {
            return java.util.Optional.empty();
        }

        @Override
        public boolean existsById(@NonNull Long aLong) {
            return false;
        }

        @Override
        public Iterable<DummyEntity> findAll() {
            return findAllResult != null ? findAllResult : Collections.emptyList();
        }

        @Override
        public Iterable<DummyEntity> findAllById(@NonNull Iterable<Long> longs) {
            return findAllByIdResult != null ? findAllByIdResult : Collections.emptyList();
        }

        @Override
        public long count() {
            return 0;
        }

        @Override
        public void deleteById(@NonNull Long aLong) {
        }

        @Override
        public void delete(@NonNull DummyEntity entity) {
        }

        @Override
        public void deleteAllById(@NonNull Iterable<? extends Long> longs) {
        }

        @Override
        public void deleteAll(@NonNull Iterable<? extends DummyEntity> entities) {
        }

        @Override
        public void deleteAll() {
        }
    }

    @BeforeEach
    void setup() {
        repo = new DummyRepositoryImpl();
        service = new DummySelectService(repo);
    }

    @Test
    void testSelectById() {
        DummyEntity entity = new DummyEntity(1L, "A", "Alpha");
        ((DummyRepositoryImpl) repo).setFindAllByIdResult(List.of(entity));

        SelectRequest req = new SelectRequest();
        req.setId(1L);

        SelectResponse<DummySelectOption> resp = service.select(req);

        assertEquals(1, resp.getRows().size());
        DummySelectOption opt = resp.getRows().get(0);
        assertEquals("A", opt.getCode());
        assertEquals("Alpha", opt.getLabel());
    }

    @Test
    void testSelectByCode() {
        SelectRequest req = new SelectRequest();
        req.setCode("B");

        SelectResponse<DummySelectOption> resp = service.select(req);

        assertEquals(1, resp.getRows().size());
        DummySelectOption opt = resp.getRows().get(0);
        assertEquals("B", opt.getCode());
        assertEquals("ByCode", opt.getLabel());
    }

    @Test
    void testSelectBySearchString() {
        SelectRequest req = new SelectRequest();
        req.setSearchString("FindMe");

        SelectResponse<DummySelectOption> resp = service.select(req);

        assertEquals(1, resp.getRows().size());
        DummySelectOption opt = resp.getRows().get(0);
        assertEquals("search", opt.getCode());
        assertEquals("FindMe", opt.getLabel());
    }

    @Test
    void testSelectAll() {
        DummyEntity entity1 = new DummyEntity(10L, "X", "Xenon");
        DummyEntity entity2 = new DummyEntity(11L, "Y", "Yttrium");
        ((DummyRepositoryImpl) repo).setFindAllResult(List.of(entity1, entity2));

        SelectRequest req = new SelectRequest();

        SelectResponse<DummySelectOption> resp = service.select(req);

        assertEquals(2, resp.getRows().size());
        assertEquals("X", resp.getRows().get(0).getCode());
        assertEquals("Y", resp.getRows().get(1).getCode());
    }

    @Test
    void testSelectEmptyResults() {
        ((DummyRepositoryImpl) repo).setFindAllResult(Collections.emptyList());

        SelectRequest req = new SelectRequest();

        SelectResponse<DummySelectOption> resp = service.select(req);

        assertNotNull(resp.getRows());
        assertTrue(resp.getRows().isEmpty());
    }
}