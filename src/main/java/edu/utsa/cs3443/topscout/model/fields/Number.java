package edu.utsa.cs3443.topscout.model.fields;

/**
 * Represents a numeric field in a form.
 * Extends Field to store and manage a numerical value.
 */
public class Number extends Field {

    /** The number the Scout entered. 0 means nothing has been entered. */
    double value;

    /**
     * Constructs a new Number field with the specified properties.
     *
     * @param id the unique identifier of the number field
     * @param label the display label of the number field
     * @param hint the hint or instructional text for the number field
     * @param required whether the number field is required
     * @param value the initial numerical value
     */
    public Number(String id, String label, String hint, boolean required, double value) {
        super(id, label, hint, required);
        this.value = value;
    }

    /**
     * Retrieves the current numerical value of the field.
     *
     * @return the current numerical value
     */
    public double getValue() {
        return value;
    }

    /**
     * Updates the numerical value of the field.
     *
     * @param value the new numerical value
     */
    public void setValue(double value) {
        this.value = value;
    }

    /**
     * Clears the number field by resetting its inherited properties
     * and setting its numerical value to zero.
     */
    @Override
    public void clear() {
        super.clear();
        this.value = 0.0;
    }

    /**
     * Checks whether the number field contains a non-zero value
     * and its inherited Field properties are filled.
     *
     * @return true if the field properties are filled and the value
     *         is greater than 0.0000001 or less than -0.0000001;
     *         false otherwise
     */
    @Override
    public boolean isFilled() {
        return super.isFilled() && (value > 0.0000001 || value < -0.0000001);
    }

    /**
     * Returns a string representation of the Number field,
     * including its numerical value and inherited Field properties.
     *
     * @return a formatted string containing the number field information
     */
    @Override
    public String toString() {
        return "Number{" +
                "value=" + value +
                "} " + super.toString();
    }
}
