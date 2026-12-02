package edu.utsa.cs3443.topscout.model.fields;

/**
 * A single-line text answer. A line break is not allowed in the answer.
 */
public class Text extends TextArea {

    /**
     * Constructs a new Text field with the specified properties.
     *
     * @param id the unique identifier of the text field
     * @param label the display label of the text field
     * @param hint the hint or instructional text for the field
     * @param required whether the text field is required
     * @param value the initial text value
     */
    public Text(String id, String label, String hint, boolean required, String value) {
        super(id, label, hint, required, value);
    }

    /**
     * Returns a string representation of the Text field,
     * including its text value and inherited field properties.
     *
     * @return a formatted string containing the text field information
     */
    public String toString() {
        return "Text{" +
                "text='" + getValue() + '\'' +
                "} " + super.toStringWithoutValue();
    }

    /**
     * Validates and updates the text field's value.
     * Rejects text containing newline characters to ensure
     * that the field contains only a single line of text.
     *
     * @param text the text string to assign to the field
     * @return true if the text is valid and successfully set;
     *         false if the text contains a newline character
     */
    @Override
    public boolean setValue(String text) {
        if (text == null || text.contains("\n") || text.contains("\r"))
            return false;
        return super.setValue(text);
    }
}