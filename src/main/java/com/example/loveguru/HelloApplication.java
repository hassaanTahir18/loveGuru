package com.example.loveguru;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class HelloApplication extends Application {
    private Stage primaryStage;
    private Scene signupScene, matchingProfilesScene, detailedProfileScene;
    private ArrayList<Profile> profiles;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;
        profiles = HardCodedProfiles.hardCodedProfiles();

        primaryStage.setTitle("Matchmaking Application");

        // Initialize scenes
        initSignupScene();
        initMatchingProfilesScene();
        initDetailedProfileScene();

        primaryStage.setScene(signupScene);
        primaryStage.show();
    }

    private void initSignupScene() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("signupScene.fxml"));
            signupScene = new Scene(loader.load());
            SignupController controller = loader.getController();
            controller.setMainApp(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void initMatchingProfilesScene() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("matchingProfilesScene.fxml"));
            matchingProfilesScene = new Scene(loader.load());
            MatchingProfilesController controller = loader.getController();
            controller.setMainApp(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void initDetailedProfileScene() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("detailedProfileScene.fxml"));
            detailedProfileScene = new Scene(loader.load());
            DetailedProfileController controller = loader.getController();
            controller.setMainApp(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void showMatchingProfilesScene() {
        primaryStage.setScene(matchingProfilesScene);
    }

    public void showDetailedProfile(Profile profile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("detailedProfileScene.fxml"));
            detailedProfileScene = new Scene(loader.load());
            DetailedProfileController controller = loader.getController();
            controller.setMainApp(this);
            controller.setProfile(profile);
        } catch (IOException e) {
            e.printStackTrace();
        }
        primaryStage.setScene(detailedProfileScene);
    }

    public ArrayList<Profile> getProfiles() {
        return profiles;
    }
}
