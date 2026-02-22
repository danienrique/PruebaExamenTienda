package Controller;

import Modelo.Usuario;
import DAO.*;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
public class LoginPantallaController implements Initializable {
    @FXML private Button iniciarSesionBT;
    @FXML private Button registrarBT;
    @FXML private TextField usuarioTV;
    @FXML private TextField contraseniaTV;
    @FXML private PasswordField contraseniaPF;
    private List<Usuario> usuarios;
    private DAOUsuario daoUsuario;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.daoUsuario = new DAOUsuarioImpl();
        usuarios = daoUsuario.usuariosObtenidos();
    }
    
    
    
    
    @FXML
    public void iniciarSesion() {
        int controlador = 0;
        Usuario usuarioEncontrado = null;

        for (Usuario aux : usuarios) {
            if (aux.getNombre().equals(usuarioTV.getText()) && aux.getPasword().equals(contraseniaPF.getText())) {
                usuarioEncontrado = aux;
                if (aux.getRol().equals("empleado")) {
                    controlador = 1;
                } else if (aux.getRol().equals("cliente")) {
                    controlador = 2;
                }
            }
        }

        if (controlador == 1) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/AdministradorPantalla.fxml"));
                Parent root = loader.load();
                // pasar usuario al siguiente controlador
                AdministradorPantallaController controller = loader.getController();
                controller.setUsuario(usuarioEncontrado);

                Stage stage = (Stage) usuarioTV.getScene().getWindow(); 
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (controlador == 2) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/EmpleadoPantalla.fxml"));
                Parent root = loader.load();
                EmpleadoPantallaController controller = loader.getController();
                controller.setUsuario(usuarioEncontrado);

                Stage stage = (Stage) usuarioTV.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            Alert alertaError = new Alert(Alert.AlertType.ERROR);
            alertaError.setTitle("Error: valores incorrectos");
            alertaError.setContentText("Usuario o contraseña incorrectos.");
            alertaError.show();
        }
    }
    
    @FXML
    public void pantallaRegistro(){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/RegistroPantalla.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) usuarioTV.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
