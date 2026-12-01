package edu.utsa.cs3443.topscout.model;

import edu.utsa.cs3443.topscout.model.fields.Field;
import java.util.ArrayList;

/**
 * Represents one checklist item in the application, corresponding to
 * one screen in the app. A task contains sections and their fields,
 * and can determine whether it is complete.
 */
public class Task {

    /** Unique identifier for this task. */
    String id;

    /** Display title of this task. */
    String title;

    /** Description providing additional information about this task. */
    String description;

    /** Indicates whether this task should be included in progress tracking. */
    boolean tracked;

    /** List of sections contained in this task. */
    ArrayList<Section> sections;

    /**
     * Constructs a Task with the specified ID and title.
     * Initializes the description as empty, tracking as enabled,
     * and creates an empty list of sections.
     *
     * @param id the unique identifier for the task
     * @param title the title of the task
     */
    public Task(String id, String title) {
        this.id = id;
        this.title = title;
        this.description = "";
        this.tracked = true;
        this.sections = new ArrayList<>();
    }

    /**
     * Adds a section to this task.
     *
     * @param section the section to add
     */
    public void addSection(Section section) {
        sections.add(section);
    }

    /**
     * Searches for a section by its title.
     *
     * @param title the title of the section to find
     * @return the matching Section, or null if no section is found
     */
    public Section getSection(String title) {
        for (Section section : sections) {
            if (section.getTitle().equals(title)) {
                return section;
            }
        }
        return null;
    }

    /**
     * Searches all sections in this task for a field with the specified ID.
     *
     * @param id the unique identifier of the field to find
     * @return the matching Field, or null if no field is found
     */
    public Field getField(String id) {
        for (Section section : sections) {
            Field field = section.getField(id);
            if (field != null) {
                return field;
            }
        }
        return null;
    }

    /**
     * Determines whether this task is complete by checking
     * that every required field has been filled.
     *
     * @return true if all required fields are filled, otherwise false
     */
    public boolean isComplete() {
        for (Section section : sections) {
            for (Field field : section.getFields()) {
                if (field.isRequired() && !field.isFilled()) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Calculates the percentage of fields that have been filled
     * across all sections in this task.
     *
     * @return the completion percentage as an integer from 0 to 100;
     *         returns 100 if the task contains no fields
     */
    public int getCompletionPercentage() {
        int totalFields = 0;
        int completedFields = 0;

        for (Section section : sections) {
            for (Field field : section.getFields()) {
                totalFields++;
                if (field.isFilled()) {
                    completedFields++;
                }
            }
        }

        if (totalFields == 0) {
            return 100; // If there are no fields, consider it complete
        }

        return (int) Math.round((double) (completedFields * 100) / totalFields); // I added a cast to double to ensure proper division and rounding
    }

    /**
     * Retrieves all fields from every section in this task.
     *
     * @return an ArrayList containing all fields in this task
     */
    public ArrayList<Field> getAllFields() {
        ArrayList<Field> allFields = new ArrayList<>();
        for (Section section : sections) {
            allFields.addAll(section.getFields());
        }
        return allFields;
    }

    /**
     * Returns a string representation of this task, including
     * its ID, title, description, tracking status, and sections.
     *
     * @return a string describing this task
     */
    @Override
    public String toString() {
        return "Task{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", tracked=" + tracked +
                ", sections=" + sections +
                '}';
    }

    /**
     * Retrieves the unique identifier of this task.
     *
     * @return the task ID
     */
    public String getId() {
        return id;
    }

    /**
     * Updates the unique identifier of this task.
     *
     * @param id the new task ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the title of this task.
     *
     * @return the task title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Updates the title of this task.
     *
     * @param title the new task title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retrieves the description of this task.
     *
     * @return the task description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Updates the description of this task.
     *
     * @param description the new task description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Checks whether this task is being tracked for project progress.
     *
     * @return true if the task is tracked, otherwise false
     */
    public boolean isTracked() {
        return tracked;
    }

    /**
     * Sets whether this task should be included in progress tracking.
     *
     * @param tracked true to track this task, otherwise false
     */
    public void setTracked(boolean tracked) {
        this.tracked = tracked;
    }
}