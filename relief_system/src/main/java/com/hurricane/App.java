package com.hurricane;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import com.model.User;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    public static String role;

    public static String currentPage = "Welcome";

    /**
     * Returns the current page being displayed in the application.
     * @return the name of the current page
     */
    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("Welcome"), 440, 956);

        stage.setTitle("Hurricane Relief");

        stage.setScene(scene);
        stage.show();
    }

    /**
     * Sets the root of the scene to the specified FXML file.
     * @param fxml the name of the FXML file (without the .fxml extension)
     * @throws IOException if loading the FXML file fails
     */
    public static void setRoot(String fxml) throws IOException {
        currentPage = fxml;
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * Sends the logged-in user to the home screen of their role
     * Victims go to VictimHome, Volunteers go to VolunteerHome
     * @param role user's role; victim or volunteer
     * @throws IOException
     */
    public static void goToHome(String role) throws IOException {
        App.role = role;
        if(User.VOLUNTEER.equals(role)) {
            setRoot("VolunteerHome");
        } else {
            setRoot("VictimHome");
        }
    }

    /**
     * Logs the user out of the application and navigates back to the welcome screen.
     * @throws IOException if navigation fails
     */
   public static void logout() throws IOException {
        App.role = null;
        setRoot("Welcome");
    }

    /**
     * Loads the specified FXML file and returns the corresponding Parent node.
     * @param fxml the name of the FXML file (without the .fxml extension)
     * @return the Parent node loaded from the FXML file
     * @throws IOException if loading the FXML file fails
     */
    private static Parent loadFXML(String fxml) throws IOException {
        var resource = App.class.getResource(fxml + ".fxml");

        System.out.println("Loading FXML: " + resource);

        if (resource == null) {
            throw new IOException("Cannot find " + fxml + ".fxml");
        }

        FXMLLoader fxmlLoader = new FXMLLoader(resource);
        return fxmlLoader.load();
    }

    /**
     * The main entry point for the application. Launches the JavaFX application.
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        launch();
    }

}