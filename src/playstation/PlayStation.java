package playstation;

import java.io.IOException;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class PlayStation {

    public static class FxApplication extends Application {

        @Override
        public void start(Stage primaryStage) {
            try {
                Parent root = AppResources.loadResponsiveFXML("login.fxml");
                Scene scene = AppResources.scene(root);

                primaryStage.setScene(scene);
                primaryStage.setTitle("Home");
                primaryStage.getIcons().add(AppResources.image("playstion-icon.png"));
                primaryStage.show();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        Application.launch(FxApplication.class, args);
    }
}
