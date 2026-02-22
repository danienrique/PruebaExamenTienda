package Controller;

import DAO.DAOProducto;
import DAO.DAOProductoImpl;
import Modelo.Producto;
import Modelo.Usuario;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class AdministradorPantallaController implements Initializable {

    @FXML private Label lblBienvenida;
    @FXML private TableView<Producto> tabla;
    @FXML private TableColumn<Producto, Integer> colId;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, Integer> colStock;
    @FXML private TextField nombreText;
    @FXML private TextField precioText;
    @FXML private TextField stockText;

    private DAOProducto daoProducto = new DAOProductoImpl();
    private ObservableList<Producto> productos;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        productos = FXCollections.observableArrayList();
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        cargarTabla();

        // Al seleccionar fila, cargar datos en los campos
        tabla.getSelectionModel().selectedItemProperty().addListener((obs, old, nuevo) -> {
            if (nuevo != null) {
                nombreText.setText(nuevo.getNombre());
                precioText.setText(String.valueOf(nuevo.getPrecio()));
                stockText.setText(String.valueOf(nuevo.getStock()));
            }
        });
    }

    private void cargarTabla() {
        productos.setAll(daoProducto.productosObtenidos());
        tabla.setItems(productos);
    }

    private Producto getProductoFormulario() {
        String nombre = nombreText.getText().trim();
        String precioStr = precioText.getText().trim();
        String stockStr = stockText.getText().trim();

        if (nombre.isEmpty() || precioStr.isEmpty() || stockStr.isEmpty()) {
            mostrarError("Rellena todos los campos.");
            return null;
        }
        try {
            double precio = Double.parseDouble(precioStr);
            int stock = Integer.parseInt(stockStr);
            return new Producto(0, nombre, precio, stock);
        } catch (NumberFormatException e) {
            mostrarError("Precio y stock deben ser numéricos.");
            return null;
        }
    }

    @FXML
    public void agregar() {
        Producto p = getProductoFormulario();
        if (p == null) return;
        if (daoProducto.aniadirProducto(p)) {
            cargarTabla();
            limpiar();
            mostrarInfo("Producto añadido correctamente.");
        } else {
            mostrarError("Error al añadir el producto.");
        }
    }

    @FXML
    public void modificar() {
        Producto seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un producto de la tabla.");
            return;
        }
        Producto p = getProductoFormulario();
        if (p == null) return;
        p.setId(seleccionado.getId());
        if (daoProducto.modificarProducto(p)) {
            cargarTabla();
            limpiar();
            mostrarInfo("Producto modificado correctamente.");
        } else {
            mostrarError("Error al modificar el producto.");
        }
    }

    @FXML
    public void eliminar() {
        Producto seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un producto de la tabla.");
            return;
        }
        if (daoProducto.eliminarProducto(seleccionado)) {
            cargarTabla();
            limpiar();
            mostrarInfo("Producto eliminado correctamente.");
        } else {
            mostrarError("Error al eliminar el producto.");
        }
    }

    @FXML
    public void limpiar() {
        nombreText.clear();
        precioText.clear();
        stockText.clear();
        tabla.getSelectionModel().clearSelection();
    }

    public void setUsuario(Usuario us) {
        lblBienvenida.setText("Bienvenido, " + us.getNombre());
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setTitle("Error");
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarInfo(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setTitle("Info");
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}