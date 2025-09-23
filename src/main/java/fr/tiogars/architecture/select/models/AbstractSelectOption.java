package fr.tiogars.architecture.select.models;

/**
 * Abstract class representing a select option with common properties.
 */
public class AbstractSelectOption {

    /**
     * The unique identifier of the select option.
     */
    private Long id;

    /**
     * The code associated with the select option.
     */
    private String code;

    /**
     * The display label of the select option.
     */
    private String label;

    /**
     * Indicates whether the select option is selected.
     */
    private boolean selected;

    /**
     * Default constructor.
     */
    public AbstractSelectOption() {
        // Default constructor
    }

    /**
     * Constructor to initialize the select option.
     *
     * @param id       the unique identifier of the select option
     * @param label    the display label of the select option
     * @param selected indicates whether the select option is selected
     */
    public AbstractSelectOption(Long id, String label, boolean selected) {
        this.id = id;
        this.label = label;
        this.selected = selected;
    }

    /**
     * Get the unique identifier of the select option.
     * 
     * @return the id
     */
    public Long getId() {
        return id;
    }

    /**
     * Get the code associated with the select option.
     * 
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * Get the display label of the select option.
     * 
     * @return the label
     */
    public String getLabel() {
        return label;
    }

    /**
     * Check if the select option is selected.
     * 
     * @return true if selected, false otherwise
     */
    public boolean isSelected() {
        return selected;
    }

    @Override
    public String toString() {
        return "AbstractSelectOption [id=" + id + ", code=" + code + ", label=" + label + ", selected=" + selected
                + "]";
    }
}