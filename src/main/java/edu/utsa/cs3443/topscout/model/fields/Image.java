package edu.utsa.cs3443.topscout.model.fields;

/**
 * Represents an image field in a form.
 * Extends TextArea to inherit common field properties and
 * store an image path as its value.
 *
 * @author
 */
public class Image extends TextArea {

    /**
     * Constructs a new Image field with the specified properties.
     *
     * @param id the unique identifier of the image field
     * @param label the display label of the image field
     * @param hint the hint or instructional text for the field
     * @param required whether the image field is required
     * @param value the image path associated with the field
     */
    public Image(String id, String label, String hint, boolean required, String value) {
        super(id, label, hint, required, value);
    }

    /**
     * Returns a string representation of the Image field,
     * including its image path and inherited field properties.
     *
     * @return a formatted string containing the image information
     */
    @Override
    public String toString() {
        return "Image{" +
                "imagePath='" + getValue() + '\'' +
                "} " + super.toStringWithoutValue();
    }

    /**
     * Updates the image path stored in this field.
     *
     * @param imagePath the new image path
     * @return true if the value was successfully set; false otherwise
     */
    @Override
    public boolean setValue(String imagePath) {
        return super.setValue(imagePath);
    }
}