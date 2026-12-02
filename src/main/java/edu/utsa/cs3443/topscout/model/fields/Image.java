package edu.utsa.cs3443.topscout.model.fields;

import java.util.ArrayList;

/**
 * An image upload area. Stores the paths of the uploaded pictures, relative to
 * the project's folder (for example "attachments/sketch.png").
 */
public class Image extends Field {

    /** Paths of the uploaded pictures, relative to the project's folder. */
    private ArrayList<String> paths;

    /**
     * Constructs a new Image field with the specified properties.
     *
     * @param id the unique identifier of the image field
     * @param label the display label of the image field
     * @param hint the hint or instructional text for the image field
     * @param required whether the image field is required
     * @param paths the saved picture paths, or null for none
     */
    public Image(String id, String label, String hint, boolean required, ArrayList<String> paths) {
        super(id, label, hint, required);
        this.paths = (paths == null) ? new ArrayList<>() : paths;
    }

    /**
     * Retrieves the paths of the uploaded pictures.
     *
     * @return the list of picture paths
     */
    public ArrayList<String> getPaths() {
        return paths;
    }

    /**
     * Replaces the list of uploaded picture paths.
     *
     * @param paths the new list of paths, or null for an empty list
     */
    public void setPaths(ArrayList<String> paths) {
        this.paths = (paths == null) ? new ArrayList<>() : paths;
    }

    /**
     * Adds one uploaded picture to the list.
     *
     * @param path the picture's path, relative to the project's folder
     */
    public void addPath(String path) {
        paths.add(path);
    }

    /**
     * Removes every picture path from this field. The picture files
     * themselves are not deleted.
     */
    @Override
    public void clear() {
        super.clear();
        paths.clear();
    }

    /**
     * Checks whether at least one picture has been uploaded.
     *
     * @return true if the inherited field properties are filled and
     *         there is at least one picture path; false otherwise
     */
    @Override
    public boolean isFilled() {
        return super.isFilled() && !paths.isEmpty();
    }

    /**
     * Returns a string representation of the Image field,
     * including its picture paths and inherited Field properties.
     *
     * @return a formatted string containing the image field information
     */
    @Override
    public String toString() {
        return "Image{" +
                "paths=" + paths +
                "} " + super.toString();
    }
}
