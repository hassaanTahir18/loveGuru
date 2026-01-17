package com.example.loveguru;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

import java.util.ArrayList;

public class SignupController {
    private HelloApplication mainApp;

    @FXML private TextField usernameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private TextField cityField;
    @FXML private TextField ageField;
    @FXML private TextField nameField;
    @FXML private TextField educationField;
    @FXML private TextField castField;
    @FXML private TextField bioField;
    @FXML private ComboBox<Hobbies> hobbyComboBox1;
    @FXML private ComboBox<Hobbies> hobbyComboBox2;
    @FXML private ComboBox<Hobbies> hobbyComboBox3;
    @FXML private ComboBox<Religion> religionComboBox;
    @FXML private ComboBox<Gender> genderComboBox;
    @FXML private Button signupButton;
    @FXML private Label errorLabel;
    @FXML private AnchorPane signupscene;
    @FXML private AnchorPane compatiblescene;

    @FXML
    private void initialize() {
        hobbyComboBox1.setItems(FXCollections.observableArrayList(Hobbies.values()));
        hobbyComboBox2.setItems(FXCollections.observableArrayList(Hobbies.values()));
        hobbyComboBox3.setItems(FXCollections.observableArrayList(Hobbies.values()));
        religionComboBox.setItems(FXCollections.observableArrayList(Religion.values()));
        genderComboBox.setItems(FXCollections.observableArrayList(Gender.values()));

        signupButton.setOnAction(e -> handleSignup());
    }

    private void handleSignup() {
        String username = usernameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();
        String city = cityField.getText();
        String age = ageField.getText();
        String name = nameField.getText();
        String education = educationField.getText();
        String cast = castField.getText();
        String bio = bioField.getText();
        Hobbies hobby1 = hobbyComboBox1.getValue();
        Hobbies hobby2 = hobbyComboBox2.getValue();
        Hobbies hobby3 = hobbyComboBox3.getValue();
        Religion religion = religionComboBox.getValue();
        Gender gender = genderComboBox.getValue();

        if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() ||
                city.isEmpty() || age.isEmpty() || name.isEmpty() || education.isEmpty() || cast.isEmpty() || bio.isEmpty() ||
                hobby1 == null || hobby2 == null || hobby3 == null || religion == null || gender == null) {
            errorLabel.setText("Please fill out all fields.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            errorLabel.setText("Passwords do not match.");
            return;
        }

        int ageInt;
        try {
            ageInt = Integer.parseInt(age);
        } catch (NumberFormatException e) {
            errorLabel.setText("Age must be a number.");
            return;
        }
        ArrayList<Hobbies> hobby=new ArrayList<>();
        hobby.add(hobby1);
        hobby.add(hobby2);
        hobby.add(hobby3);
        Profile profile = new Profile(username, email, password, city, ageInt, name, education, cast, bio, hobby, religion, gender);
        mainApp.getProfiles().add(profile);

        signupscene.setVisible(false);
        compatiblescene.setVisible(true);
    }

    public void setMainApp(HelloApplication mainApp) {
        this.mainApp = mainApp;
    }
}
