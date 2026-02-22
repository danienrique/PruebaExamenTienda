package Controller;

import Modelo.Usuario;
import DAO.*;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegistroPantallaController implements Initializable {

    @FXML
    private TextField usuarioTF;
    @FXML
    private TextField contraseniaTF;
    @FXML
    private TextField confirmarContraseniaTF;
    @FXML
    private TextField correoElectronicoTF;
    @FXML
    private Button registrarseBT;
    @FXML
    private Button inicioSesionBT;
    @FXML
    private CheckBox administradorCheckBox;

    private DAOUsuario daoUsuario;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.daoUsuario = new DAOUsuarioImpl();
    }

    @FXML
    public void registrarsePantallaRegistro() {
        Usuario nuevoUser;
        if (!contraseniaTF.getText().isEmpty() && !usuarioTF.getText().isEmpty()
                && !confirmarContraseniaTF.getText().isEmpty() && !correoElectronicoTF.getText().isEmpty()) {
            if (contraseniaTF.getText().equals(confirmarContraseniaTF.getText())) {
                if (administradorCheckBox.isSelected()) {
                    nuevoUser = new Usuario(usuarioTF.getText(), correoElectronicoTF.getText(), contraseniaTF.getText(), "empleado");
                    daoUsuario.aniadirUsuario(nuevoUser);
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/AdministradorPantalla.fxml"));
                        Parent root = loader.load();
                        // pasar usuario al siguiente controlador
                        AdministradorPantallaController controller = loader.getController();
                        controller.setUsuario(nuevoUser);

                        Stage stage = (Stage) usuarioTF.getScene().getWindow(); 
                        stage.setScene(new Scene(root));
                        stage.show();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    nuevoUser = new Usuario(usuarioTF.getText(), correoElectronicoTF.getText(), contraseniaTF.getText(), "cliente");
                    daoUsuario.aniadirUsuario(nuevoUser);
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/AdministradorPantalla.fxml"));
                        Parent root = loader.load();
                        // pasar usuario al siguiente controlador
                        AdministradorPantallaController controller = loader.getController();
                        controller.setUsuario(nuevoUser);

                        Stage stage = (Stage) usuarioTF.getScene().getWindow(); 
                        stage.setScene(new Scene(root));
                        stage.show();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } else{
                Alert alerta = new Alert(Alert.AlertType.ERROR);
                alerta.setTitle("Error");
                alerta.setContentText("Ha ocurrido un error, contraseña incorrecta.");
                alerta.show();
            }
        } else{
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setContentText("Ha ocurrido un error, falta de datos.");
            alerta.show();
        }
    }

    @FXML
    public void volverPantallaInicio() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/LoginPantalla.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) usuarioTF.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
