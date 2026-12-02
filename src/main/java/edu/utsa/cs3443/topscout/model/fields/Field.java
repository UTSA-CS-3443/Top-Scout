package edu.utsa.cs3443.topscout.model.fields;

/**
 * Represents a field in a form, storing its identifier, display label,
 * hint text, and whether the field is required. Every kind of answer
 * (text, date, number, radio, image, contact) extends this class.
 */
public class Field {

    /** Unique identifier of this field, such as "unit-leader". */
    private String id;

    /** The question or heading shown to the Scout. */
    private String label;

    /** Extra guidance shown under the label. */
    private String hint;

    /** True if the task cannot be complete until this field is filled. */
    private boolean required;

    /**
     * Constructs a new Field with the specified properties.
     *
     * @param id the unique identifier of the field
     * @param label the display label of the field
     * @param hint the hint or instructional text for the field
     * @param required whether the field is required
     */
    public Field(String id, String label, String hint, boolean required) {
        this.id = id;
        this.label = label;
        this.hint = hint;
        this.required = required;
    }

    /** Empties the Scout's answer. A field keeps its id, label, hint, and required flag. */
    public void clear() {
        // Subclasses clear their own answer. The question itself stays.
    }

    /**
     * Checks whether the field contains a valid identifier and label.
     *
     * @return true if both the ID and label are non-null and non-empty;
     *         false otherwise
     */
    public boolean isFilled() {
        return id != null && !id.isEmpty() &&
                label != null && !label.isEmpty();
    }

    /**
     * Returns a string representation of the Field, including
     * its properties and completion status.
     *
     * @return a formatted string containing the field information
     */
    public String toString() {
        return "Field{" +
                "id='" + id + '\'' +
                ", label='" + label + '\'' +
                ", hint='" + hint + '\'' +
                ", required=" + required +
                ", completed=" + isFilled() +
                '}';
    }

    /**
     * Retrieves the field's unique identifier.
     *
     * @return the field ID
     */
    public String getId() {
        return id;
    }

    /**
     * Updates the field's unique identifier.
     *
     * @param id the new field ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the field's display label.
     *
     * @return the field label
     */
    public String getLabel() {
        return label;
    }

    /**
     * Updates the field's display label.
     *
     * @param label the new field label
     */
    public void setLabel(String label) {
        this.label = label;
    }

    /**
     * Retrieves the field's hint text.
     *
     * @return the field hint
     */
    public String getHint() {
        return hint;
    }

    /**
     * Updates the field's hint text.
     *
     * @param hint the new field hint
     */
    public void setHint(String hint) {
        this.hint = hint;
    }

    /**
     * Checks whether the field is required.
     *
     * @return true if the field is required; false otherwise
     */
    public boolean isRequired() {
        return required;
    }

    /**
     * Updates whether the field is required.
     *
     * @param required the new required status
     */
    public void setRequired(boolean required) {
        this.required = required;
    }
}
