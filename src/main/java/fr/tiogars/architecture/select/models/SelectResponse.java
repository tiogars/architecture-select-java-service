package fr.tiogars.architecture.select.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Class representing a response for selecting entities.
 * @param <SelectOption> the type of select option
 */
public class SelectResponse<SelectOption extends AbstractSelectOption> {

    /**
     * The list of select options in the response.
     */
    private List<SelectOption> rows;

    /**
     * Default constructor initializing an empty list of select options.
     */
    public SelectResponse() {
        this.rows = new ArrayList<>();
    }

    /**
     * Get the list of select options.
     * @return the list of select options
     */
    public List<SelectOption> getRows() {
        return rows;
    }

    /**
     * Set the list of select options.
     *
     * @param rows the list of select options to set
     */
    public void setRows(List<SelectOption> rows) {
        this.rows = rows;
    }

    /**
     * Get the string representation of the response.
     * 
     * @return the string representation
     */
    @Override
    public String toString() {
        return "SelectServiceResponse{" +
                "rows=" + rows +
                '}';
    }
}