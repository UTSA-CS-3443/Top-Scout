package edu.utsa.cs3443.topscout.model.fields;

/**
 * Represents a radio button field in a form.
 * Extends Field to include a selection state indicating
 * whether the radio button is currently selected.
 */
public class RadioButton extends Field {
    private boolean selected;

    /**
     * Constructs a new RadioButton with the specified properties.
     *
     * @param id the unique identifier of the radio button
     * @param label the display label of the radio button
     * @param hint the hint or instructional text for the radio button
     * @param required whether the radio button is required
     * @param selected whether the radio button is initially selected
     */
    public RadioButton(String id, String label, String hint, boolean required, boolean selected) {
        super(id, label, hint, required);
        this.selected = selected;
    }

    /**
     * Checks whether the radio button is currently selected.
     *
     * @return true if the radio button is selected; false otherwise
     */
    public boolean isSelected() {
        return selected;
    }

    /**
     * Updates the selection state of the radio button.
     *
     * @param selected the new selection state
     */
    public void setSelected(boolean selected) {
        this.selected = selected;
    }
}
