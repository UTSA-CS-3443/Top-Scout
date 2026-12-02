package edu.utsa.cs3443.topscout.model.fields;

/**
 * Represents a text area field in a form.
 * Extends Field to include a value that can be entered or stored.
 */
public class TextArea extends Field {

    /** The text the Scout entered. Empty if nothing has been entered. */
    private String value;

    /**
     * Constructs a new TextArea with the specified properties.
     *
     * @param id the unique identifier of the text area
     * @param label the display label of the text area
     * @param hint the hint or instructional text for the text area
     * @param required whether the text area is required
     * @param value the initial value of the text area
     */
    public TextArea(String id, String label, String hint, boolean required, String value) {
        super(id, label, hint, required);
        this.value = value;
    }

    /**
     * Clears the text area and resets its value.
     * Calls the parent clear method to reset inherited properties,
     * then sets the text area value to an empty string.
     */
    @Override
    public void clear() {
        super.clear();
        this.value = "";
    }

    /**
     * Checks whether the text area has been filled.
     * Verifies that the inherited field properties and the text area
     * value are both populated.
     *
     * @return true if the field properties and value are non-null
     *         and non-empty; false otherwise
     */
    @Override
    public boolean isFilled() {
        return super.isFilled() && value != null && !value.isEmpty();
    }

    /**
     * Retrieves the current value of the text area.
     *
     * @return the text area's current value
     */
    public String getValue() {
        return value;
    }

    /**
     * Updates the value of the text area.
     *
     * @param value the new value to assign to the text area
     * @return true after the value has been assigned
     */
    public boolean setValue(String value) {
        this.value = value;
        return true;
    }

    /**
     * Returns a string representation of the TextArea,
     * including its value and inherited Field properties.
     *
     * @return a formatted string containing the text area information
     */
    @Override
    public String toString() {
        return "TextArea{" +
                "text='" + value + '\'' +
                "} " + super.toString();
    }

    /**
     * Returns the string representation of the inherited Field
     * properties without including the text area's value.
     *
     * @return a formatted string containing the Field information
     */
    protected String toStringWithoutValue() {
        return super.toString();
    }
}
