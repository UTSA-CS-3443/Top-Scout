package edu.utsa.cs3443.topscout.model.fields;

import java.util.ArrayList;

/**
 * A group of radio buttons where the Scout picks one choice, such as Troop,
 * Crew, or Skipper. Stores the choices and the one that is selected.
 */
public class RadioButton extends Field {

    /** The choices the Scout can pick from. */
    private ArrayList<String> options;

    /** The selected choice, or an empty string if nothing is selected. */
    private String value;

    /**
     * Constructs a new RadioButton field with the specified properties.
     *
     * @param id the unique identifier of the field
     * @param label the display label of the field
     * @param hint the hint or instructional text for the field
     * @param required whether the field is required
     * @param options the choices to pick from, or null for none
     * @param value the selected choice, or null or empty for nothing selected
     */
    public RadioButton(String id, String label, String hint, boolean required,
                       ArrayList<String> options, String value) {
        super(id, label, hint, required);
        this.options = (options == null) ? new ArrayList<>() : options;
        this.value = (value == null) ? "" : value;
    }

    /**
     * Retrieves the choices the Scout can pick from.
     *
     * @return the list of options
     */
    public ArrayList<String> getOptions() {
        return options;
    }

    /**
     * Retrieves the selected choice.
     *
     * @return the selected option, or an empty string if nothing is selected
     */
    public String getValue() {
        return value;
    }

    /**
     * Selects a choice. The value must be empty (nothing selected) or one of the options.
     *
     * @return true if accepted, false if the value is not one of the options
     */
    public boolean setValue(String value) {
        if (value == null || (!value.isEmpty() && !options.contains(value))) {
            return false;
        }
        this.value = value;
        return true;
    }

    /**
     * Clears the selection so no choice is picked.
     */
    @Override
    public void clear() {
        super.clear();
        this.value = "";
    }

    /**
     * Checks whether a choice has been selected.
     *
     * @return true if the inherited field properties are filled and
     *         a choice is selected; false otherwise
     */
    @Override
    public boolean isFilled() {
        return super.isFilled() && !value.isEmpty();
    }

    /**
     * Returns a string representation of the RadioButton field,
     * including its options, selected value, and inherited Field properties.
     *
     * @return a formatted string containing the radio button information
     */
    @Override
    public String toString() {
        return "RadioButton{" +
                "options=" + options +
                ", value='" + value + '\'' +
                "} " + super.toString();
    }
}
