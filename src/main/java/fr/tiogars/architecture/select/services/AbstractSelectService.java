package fr.tiogars.architecture.select.services;

import java.util.List;
import java.util.stream.StreamSupport;

import org.springframework.data.repository.CrudRepository;

import fr.tiogars.architecture.select.models.AbstractSelectOption;
import fr.tiogars.architecture.select.models.SelectRequest;
import fr.tiogars.architecture.select.models.SelectResponse;

/**
 * Abstract class for select services that provides a common structure
 * for selecting entities and converting them to models.
 * @param <Entity> the type of entity
 * @param <Model> the type of model
 * @param <SelectOption> the type of select option
 * @param <SelectRepository> the type of repository
 */
public abstract class AbstractSelectService<Entity, Model, SelectOption extends AbstractSelectOption, SelectRepository extends CrudRepository<Entity, Long>> {

    /**
     * The repository used for pagination and sorting operations.
     */
    public SelectRepository repository;

    /**
     * Constructor to initialize the repository.
     *
     * @param repository the repository used for pagination and sorting operations
     */
    public AbstractSelectService(SelectRepository repository) {
        this.repository = repository;
    }

    /**
     * Convert an entity to a model.
     * 
     * @param entity the entity to convert
     * @return the converted model
     */
    public abstract Model toModel(Entity entity);

    /**
     * Convert a model to a select option.
     * 
     * @param model the model to convert
     * @return the converted select option
     */
    public abstract SelectOption toSelectOptions(Model model);

    /**
     * Find all entities.
     * 
     * @return an iterable of all entities
     */
    protected abstract Iterable<Entity> findAll();

    /**
     * Find entities by code.
     * 
     * @param code the code to search for
     * @return an iterable of entities matching the code
     */
    protected abstract Iterable<Entity> findByCode(String code);

    /**
     * Find entities by a search string.
     * 
     * @param searchString the search string to use
     * @return an iterable of entities matching the search string
     */
    protected abstract Iterable<Entity> findBy(String searchString);

    /**
     * Select entities based on the provided request and convert them to select
     * options.
     * 
     * @param request the select request containing search criteria
     * @return a select response containing the list of select options
     */
    public SelectResponse<SelectOption> select(SelectRequest request) {

        SelectResponse<SelectOption> response = new SelectResponse<>();

        Iterable<Entity> entities;

        // Search for entities based on the search request
        if (request.getId() != null) {
            entities = repository.findAllById(List.of(request.getId()));
        } else if (request.getCode() != null && !request.getCode().isEmpty()) {
            entities = findByCode(request.getCode());
        } else if (request.getSearchString() != null && !request.getSearchString().isEmpty()) {
            entities = findBy(request.getSearchString());
        } else {
            entities = findAll();
        }

        // If no entities are found, return an empty search response
        // Convert entities to models
        List<Model> models = StreamSupport.stream(entities.spliterator(), false)
                .map(this::toModel)
                .toList();

        // If no models are found, return an empty search response
        // Convert models to search results
        List<SelectOption> rows = models.stream()
                .map(this::toSelectOptions)
                .toList();

        response.setRows(rows);

        return response;
    }
}