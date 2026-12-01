package edu.utsa.cs3443.topscout.model;

import edu.utsa.cs3443.topscout.model.fields.Field;
import java.util.ArrayList;

/**
 * Represents a group of fields displayed under one heading on a task screen.
 * A section contains a title, an optional hint, and a list of fields.
 */
public class Section {

    // TODO: Add the attributes and methods from the UML design

    /** The title displayed for this section. */
    private String title;

    /** Additional information or instructions for this section. */
    private String hint;

    /** List of fields contained in this section. */
    private ArrayList<Field> fields;

    /**
     * Constructs a Section with the specified title.
     * Initializes the hint as an empty string and creates an empty field list.
     *
     * @param title the title of the section
     */
    public Section(String title) {
        this.title = title;
        this.hint = "";
        this.fields = new ArrayList<>();
    }

    /**
     * Adds a field to this section.
     *
     * @param field the field to add to the section
     */
    public void addField(Field field) {
        fields.add(field);
    }

    /**
     * Searches for a field using its unique ID.
     *
     * @param id the ID of the field to find
     * @return the matching Field if found, or null if no field has that ID
     */
    public Field getField(String id) {
        for (Field field : fields) {
            if (field.getId().equals(id)) {
                return field;
            }
        }
        return null;
    }

    /**
     * Retrieves the list of fields contained in this section.
     *
     * @return the list of fields
     */
    public ArrayList<Field> getFields() {
        return fields;
    }

    /**
     * Retrieves the title of this section.
     *
     * @return the section title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Updates the title of this section.
     *
     * @param title the new title for the section
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retrieves the hint associated with this section.
     *
     * @return the section hint
     */
    public String getHint() {
        return hint;
    }

    /**
     * Updates the hint associated with this section.
     *
     * @param hint the new hint for the section
     */
    public void setHint(String hint) {
        this.hint = hint;
    }
}