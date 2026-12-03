
package com.unpri.charactermanager;

import java.net.URL;

import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.view.CharacterController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        URL fxmlLocation = getClass().getResource(
            "/com/unpri/charactermanager/view/CharacterView.fxml"
        );

        if (fxmlLocation == null) {
            throw new IllegalStateException(
                "File CharacterView.fxml tidak ditemukan."
            );
        }

        FXMLLoader loader = new FXMLLoader(fxmlLocation);
        Parent root = loader.load();

        CharacterController controller = loader.getController();

        if (controller == null) {
            throw new IllegalStateException(
                "CharacterController gagal dimuat dari FXML."
            );
        }

        controller.setManager(new CharacterManager());

        Scene scene = new Scene(root);

        stage.setTitle("Character Manager v0.7");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
