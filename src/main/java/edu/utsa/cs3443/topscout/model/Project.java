package edu.utsa.cs3443.topscout.model;

import java.util.ArrayList;

/**
 * Represents a Scout's saved Eagle project and serves as the root
 * of the project model. Stores project information and manages
 * the stages and tasks associated with the project.
 */
public class Project {

    /** Unique identifier of this project. Also the name of its folder on disk. */
    private String id;

    /** The name the Scout gave the project. */
    private String title;

    /** The id of the template this project was created from. */
    private String templateId;

    /** Version of the saved file layout, so later versions can read older files. */
    private int schemaVersion;

    /** When the project was created, as text. Used to sort the home screen. */
    private String createdDate;

    /** The stages of the project. Each stage holds its tasks. */
    private ArrayList<ProjectStage> stages;

    /**
     * Constructs a new Project with the specified title.
     * Initializes the project ID using the title and creates
     * an empty list of project stages.
     *
     * @param title the title of the project
     */
    public Project(String title) {
        this.id = title;
        this.title = title;
        this.stages = new ArrayList<>();
    }

    /**
     * Adds a stage to the project's list of stages.
     *
     * @param stage the ProjectStage to add
     */
    public void addStage(ProjectStage stage) {
        stages.add(stage);
    }

    /**
     * Searches for a project stage using its unique identifier.
     *
     * @param stageId the ID of the stage to find
     * @return the matching ProjectStage, or null if no matching
     *         stage is found
     */
    public ProjectStage getStage(String stageId) {
        for (ProjectStage stage : stages) {
            if (stage.getId().equals(stageId)) {
                return stage;
            }
        }
        return null;
    }

    /**
     * Calculates the total number of tracked tasks across all
     * stages in the project.
     *
     * @return the total number of tracked tasks
     */
    public int getTrackedTaskCount() {
        int count = 0;
        for (ProjectStage stage : stages) {
            count += stage.getTrackedTaskCount();
        }
        return count;
    }

    /**
     * Calculates the total number of completed tasks across all
     * stages in the project.
     *
     * @return the total number of completed tasks
     */
    public int getCompletedTaskCount() {
        int count = 0;
        for (ProjectStage stage : stages) {
            count += stage.getCompletedTaskCount();
        }
        return count;
    }

    /**
     * Calculates the project's overall completion percentage
     * based on the number of completed and tracked tasks.
     *
     * @return the project completion percentage as an integer
     *         between 0 and 100; returns 100 if there are no
     *         tracked tasks
     */
    public int getProgressPercent() {
        int trackedTaskCount = getTrackedTaskCount();
        if (trackedTaskCount == 0) {
            return 100; // If there are no tracked tasks, consider the project complete
        }
        return (int) Math.round((double) getCompletedTaskCount() / trackedTaskCount * 100);
    }

    // Getters and setters

    /**
     * Retrieves the project's unique identifier.
     *
     * @return the project ID
     */
    public String getId() {
        return id;
    }

    /**
     * Updates the project's unique identifier.
     *
     * @param id the new project ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the project's title.
     *
     * @return the project title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Updates the project's title.
     *
     * @param title the new project title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retrieves the ID of the template associated with the project.
     *
     * @return the project template ID
     */
    public String getTemplateId() {
        return templateId;
    }

    /**
     * Updates the ID of the template associated with the project.
     *
     * @param templateId the new project template ID
     */
    public void setTemplateId(String templateId) {
        this.templateId = templateId;
    }

    /**
     * Retrieves the project's schema version.
     *
     * @return the schema version number
     */
    public int getSchemaVersion() {
        return schemaVersion;
    }

    /**
     * Updates the project's schema version.
     *
     * @param schemaVersion the new schema version number
     */
    public void setSchemaVersion(int schemaVersion) {
        this.schemaVersion = schemaVersion;
    }

    /**
     * Retrieves the date the project was created.
     *
     * @return the project's creation date
     */
    public String getCreatedDate() {
        return createdDate;
    }

    /**
     * Updates the project's creation date.
     *
     * @param createdDate the new project creation date
     */
    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    /**
     * Returns a string representation of the Project, including
     * its identifying information and associated project stages.
     *
     * @return a formatted string containing the project information
     */
    public String toString() {
        return "Project{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", templateId='" + templateId + '\'' +
                ", schemaVersion=" + schemaVersion +
                ", createdDate='" + createdDate + '\'' +
                ", stages=" + stages +
                '}';
    }
}