package edu.utsa.cs3443.topscout.model;
import java.util.ArrayList;

/**
 * One of the three stages (The Proposal, Before The Project, After The Project). Holds a list of tasks and reports its own progress.
 */
public class ProjectStage {

    // TODO: Add the attributes and methods from the UML design

    /** Unique identifier for this project stage. */
    private String id;

    /** Title or name of this project stage. */
    private String title;

    /** List of tasks associated with this project stage. */
    private ArrayList<Task> tasks;

    /**
     * Constructs a ProjectStage with the specified ID and title.
     * Initializes an empty list of tasks.
     *
     * @param id the unique identifier for the stage
     * @param title the title of the stage
     */
    public ProjectStage(String id, String title) {
        this.id = id;
        this.title = title;
        this.tasks = new ArrayList<>();
    }

    /**
     * Counts the number of tasks in this stage that are being tracked.
     *
     * @return the number of tracked tasks
     */
    public int getTrackedTaskCount() {
        int count = 0;
        for (Task task : tasks) {
            if (task.tracked) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the number of tasks in this stage that have been completed.
     *
     * @return the number of completed tasks
     */
    public int getCompletedTaskCount() {
        int count = 0;
        for (Task task : tasks) {
            if (task.tracked && task.isComplete()) { // untracked tasks (notes) never count toward progress
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the completion percentage of this stage based on its
     * tracked tasks. If no tasks are tracked, the stage is considered
     * 100% complete.
     *
     * @return the stage's completion percentage as an integer from 0 to 100
     */
    public int getProgressPercent() {
        int trackedTaskCount = getTrackedTaskCount();
        if (trackedTaskCount == 0) {
            return 100; // If there are no tracked tasks, consider the stage complete
        }
        return (int) Math.round((double) getCompletedTaskCount() / trackedTaskCount * 100);
    }

    /**
     * Retrieves the unique identifier of this stage.
     *
     * @return the stage ID
     */
    public String getId() {
        return id;
    }

    /**
     * Updates the unique identifier of this stage.
     *
     * @param id the new stage ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the title of this stage.
     *
     * @return the stage title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Updates the title of this stage.
     *
     * @param title the new stage title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retrieves the list of tasks associated with this stage.
     *
     * @return the list of tasks
     */
    public ArrayList<Task> getTasks() {
        return tasks;
    }

    /**
     * Adds a task to this stage.
     *
     * @param task the task to add
     */
    public void addTask(Task task) {
        tasks.add(task);
    }

    /**
     * Returns a string representation of this project stage,
     * including its ID, title, and tasks.
     *
     * @return a string describing this project stage
     */
    @Override
    public String toString() {
        return "ProjectStage{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", tasks=" + tasks +
                '}';
    }
}