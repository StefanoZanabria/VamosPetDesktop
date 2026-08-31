package com.veterinaria.desktop.vamospetdesktop;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.kordamp.bootstrapfx.BootstrapFX;
import java.io.IOException;

public class HelloController {

    @FXML private TextField emailInput;
    @FXML private PasswordField passwordInput;
    @FXML private Label mensajeLabel;

    @FXML
    protected void onRegistrarseClick() {
        String email = emailInput.getText();
        String password = passwordInput.getText();

        if (email.isEmpty() || password.isEmpty()) {
            mostrarError("⚠️ Ingrese un correo y contraseña para registrarse.");
            return;
        }

        if (UsuarioDAO.existeCorreo(email)) {
            mostrarError("⚠️ Este correo ya está registrado. Inicie sesión.");
            return;
        }

        UsuarioDAO.registrarCliente(email, password);
        mensajeLabel.setText("✅ ¡Registro exitoso! Ya puede Iniciar Sesión.");
        mensajeLabel.getStyleClass().setAll("lbl", "lbl-success");
        emailInput.clear();
        passwordInput.clear();
    }

    @FXML
    protected void onLoginClienteClick() throws IOException {
        procesarLogin(1); // Entra como cliente
    }

    @FXML
    protected void onLoginAdminClick() throws IOException {
        procesarLogin(2); // Entra como admin
    }

    private void procesarLogin(int rolIntentado) throws IOException {
        String email = emailInput.getText();
        String password = passwordInput.getText();

        if (email.isEmpty() || password.isEmpty()) {
            mostrarError("⚠️ Por favor, completa todos los campos.");
            return;
        }

        if (!UsuarioDAO.existeCorreo(email)) {
            mostrarError("❌ Cuenta no encontrada. Primero tiene que registrarse.");
            return;
        }

        Usuario usuarioValidado = UsuarioDAO.iniciarSesion(email, password, rolIntentado);

        if (usuarioValidado == null) {
            mostrarError("⛔ Acceso denegado o contraseña incorrecta.");
            return;
        }

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("dashboard-view.fxml"));
        Scene dashboardScene = new Scene(fxmlLoader.load(), 1000, 700);
        dashboardScene.getStylesheets().add(BootstrapFX.bootstrapFXStylesheet());

        DashboardController dashboardController = fxmlLoader.getController();
        dashboardController.setUsuarioLogueado(usuarioValidado);

        Stage ventanaActual = (Stage) emailInput.getScene().getWindow();
        ventanaActual.setScene(dashboardScene);
        ventanaActual.centerOnScreen();
    }

    private void mostrarError(String mensaje) {
        mensajeLabel.setText(mensaje);
        mensajeLabel.getStyleClass().setAll("lbl", "lbl-danger");
    }
}