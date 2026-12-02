package Controlador;

import Modelo.BajoElectrico;
import Modelo.GuitarraElectrica;
import Modelo.Instrumento;
import Persistencia.InstrumentoDAO;
import Persistencia.InstrumentoDAOIMP;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class Controlador {

    private  final InstrumentoDAO instrumentoDAO = new InstrumentoDAOIMP();
    /*Atributos generales*/
    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtMarca;
    @FXML
    private TextField txtModelo;
    @FXML
    private TextField txtAnfab;

    /*Atributos Guitarrita*/
    @FXML
    private TextField txtCatncug;

    /*Atributos Bajito*/
    @FXML
    private TextField txtCatncub;

    /*Atributos Ins Acustico*/
    @FXML
    private TextField txtMadera;
    @FXML
    private CheckBox chkCambioCej;
  /*Tabla*/
    @FXML
    private TableView<Instrumento> tabla;
    @FXML
    private TableColumn<Instrumento, String> colCod;
    @FXML
    private TableColumn<Instrumento, String> colTipo;
    @FXML
    private TableColumn<Instrumento, String> colMarca;
    @FXML
    private TableColumn<Instrumento, String> colModelo;
    @FXML
    private TableColumn<Instrumento, String> colCliente;
    @FXML
    private TableColumn<Instrumento, String> colEstado;

    /*Cosas Generales*/
    @FXML
    private Label error;
    @FXML
    private ComboBox<String> CmbInst;
    @FXML
    private ComboBox<String> CmbTipPuen;
    @FXML
    private ComboBox<String> CmbTipCirc;
    @FXML
    public void initialize() {
        CmbInst.getItems().addAll("Guitarra Electrica", "Bajo Electrico", "Instrumento Acustico");
        CmbTipPuen.getItems().addAll("Fijo", "Flotante", "Tremolo");
        CmbTipCirc.getItems().addAll("Activo", "Pasivo");

        CmbInst.setOnAction(e -> actualizarCamposPorTipo());
        actualizarCamposPorTipo();
    }

    private void actualizarCamposPorTipo() {
        String tipo = CmbInst.getValue();

        boolean esTipo1 = "Guitarra Electrica".equals(tipo);
        boolean esTipo2 = "Bajo Electrico".equals(tipo);
        boolean esTipo3 = "Instrumento Acustico".equals(tipo);

        txtCatncug.setDisable(!esTipo1);
        CmbTipPuen.setDisable(!esTipo1);

        txtCatncub.setDisable(!esTipo2);
        CmbTipCirc.setDisable(!esTipo2);

        txtMadera.setDisable(!esTipo3);
        chkCambioCej.setDisable(!esTipo3);
    }

    public void onRegistrar(ActionEvent actionEvent) {
    }

    public void onEliminar(ActionEvent actionEvent) {
    }

    public void onEditar(ActionEvent actionEvent) {
    }
}
