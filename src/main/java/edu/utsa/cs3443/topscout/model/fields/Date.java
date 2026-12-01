package edu.utsa.cs3443.topscout.model.fields;

/**
 * Represents a date field in a form.
 * Extends TextArea to inherit common field properties and
 * store a date as its value.
 */
public class Date extends TextArea {

    /**
     * Constructs a new Date field with the specified properties.
     *
     * @param id the unique identifier of the date field
     * @param label the display label of the date field
     * @param hint the hint or instructional text for the field
     * @param required whether the date field is required
     * @param value the initial date value
     */
    public Date(String id, String label, String hint, boolean required, String value) {
        super(id, label, hint, required, value);
    }

    /**
     * Returns a string representation of the Date field,
     * including its date value and inherited field properties.
     *
     * @return a formatted string containing the date information
     */
    public String toString() {
        return "Date{" +
                "date='" + getValue() + '\'' +
                "} " + super.toStringWithoutValue();
    }

    /**
     * Validates and updates the date field's value.
     * The date must follow the YYYY/MM/DD format.
     *
     * @param date the date string to assign to the field
     * @return true if the date matches the required format and
     *         is successfully set; false otherwise
     */
    @Override
    public boolean setValue(String date) {
        if (date == null || !date.matches("\\d{4}/\\d{2}/\\d{2}")) {
            return false;
        }
        return super.setValue(date);
    }
}