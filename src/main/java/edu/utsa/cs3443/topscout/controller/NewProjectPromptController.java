package edu.utsa.cs3443.topscout.controller;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseDragEvent;

import java.io.IOException;

public class NewProjectPromptController extends BaseScreenController{
    /** The screen that shows one project's Proposal tasks. */
    private static final String OVERVIEW_SCREEN = "project-overview-view.fxml";

    @FXML
    private TextField projectNameTextField;

    @FXML
    public void initialize(){

    }
    @FXML
    void onCancelClick(ActionEvent event) {

    }

    @FXML
    void onOkClick(ActionEvent event) {
        if (!projectNameTextField.getText().isEmpty()){
            // Name was left empty
        }
        else {
            try {
                currentProject = manager.createProject(projectNameTextField.getText().trim());
                switchScreen(OVERVIEW_SCREEN);
            } catch (IOException e) {
                showError("The project could not be created: " + e.getMessage());
            }
        }
    }

}
