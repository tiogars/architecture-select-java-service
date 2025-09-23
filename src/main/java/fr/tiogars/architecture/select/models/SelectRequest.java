package fr.tiogars.architecture.select.models;

/**
 * Class representing a request for selecting entities.
 */
public class SelectRequest {

    /**
     * The ID of the entity to select (optional).
     */
    private Long id;

    /**
     * The code of the entity to select (optional).
     */
    private String code;

    /**
     * The search string to filter entities (optional).
     */
    private String searchString;

    /**
     * Default constructor.
     */
    public SelectRequest() {
        this.id = null;
        this.code = null;
        this.searchString = null;
    }

    /**
     * Constructor with search string.
     *
     * @param searchString the search string to filter entities
     */
    public SelectRequest(String searchString) {
        this.searchString = searchString;
    }

    /**
     * Get the ID.
     * 
     * @return the ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Set the ID.
     * 
     * @param id the ID to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Get the code.
     * 
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * Set the code.
     * 
     * @param code the code to set
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Get the search string.
     * 
     * @return the search string
     */
    public String getSearchString() {
        return searchString;
    }

    /**
     * Set the search string.
     * 
     * @param searchString the search string to set
     */
    public void setSearchString(String searchString) {
        this.searchString = searchString;
    }

    @Override
    public String toString() {
        return "SelectRequest [id=" + id + ", code=" + code + ", searchString=" + searchString + "]";
    }
}
