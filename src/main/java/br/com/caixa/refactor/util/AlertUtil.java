package br.com.caixa.refactor.util;

import java.util.Objects;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.DialogPane;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public final class AlertUtil {

    private AlertUtil() {
    }

    public static void erro(String header, String message) {
        show(AlertType.ERROR,
                "Erro",
                header,
                message);
    }

    public static void sucesso(String header, String message) {
        show(AlertType.INFORMATION,
                "Sucesso",
                header,
                message);
    }

    public static void aviso(String header, String message) {
        show(AlertType.WARNING,
                "Aviso",
                header,
                message);
    }

    public static void info(String header, String message) {
        show(AlertType.INFORMATION,
                "Informação",
                header,
                message);
    }

    private static void show(AlertType type, String title,String header,String message) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(message);

        configurarEstilo(alert);

        alert.showAndWait();
    }

    private static void configurarEstilo(Alert alert) {

        DialogPane dialogPane = alert.getDialogPane();

        dialogPane.getStylesheets().add(
                Objects.requireNonNull(
                        AlertUtil.class.getResource("/css/app.css"))
                        .toExternalForm());

        dialogPane.getStyleClass().add("alert-caixa");

        Stage stage = (Stage) dialogPane
                .getScene()
                .getWindow();

        stage.getIcons().add(
                new Image(
                        Objects.requireNonNull(
                                AlertUtil.class.getResourceAsStream(
                                        "/images/caixa-logo.png"))));
    }
}
