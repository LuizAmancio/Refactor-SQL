package br.com.caixa.refactor;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.Objects;

/**
 * JavaFX App
 */
@Slf4j
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 540, 480);
        stage.setTitle("Refactor SQL - SIOPI");
        stage.getIcons().add(
                new Image(
                    Objects.requireNonNull(
                        getClass().getResourceAsStream("/images/caixa-logo.png")
                    )
                )
            );
        
        scene.getStylesheets().add(
                Objects.requireNonNull(
                        getClass().getResource("/css/app.css"))
                        .toExternalForm());
        
        stage.setScene(scene);
        stage.show();
        
        log.info("SIOPI-REVALIDA INICIALIZAÇÃO CONCLUÍDA");
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
    	log.info("{}.fxml carregado com sucesso", fxml);
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
    	log.info("SIOPI-REVALIDA INICIANDO");
        launch();
    }

}