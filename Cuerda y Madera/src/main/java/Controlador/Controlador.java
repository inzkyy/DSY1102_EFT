package Controlador;

import Modelo.*;
import Persistencia.InstrumentoDAO;
import Persistencia.InstrumentoDAOIMP;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class Controlador {

    private  final InstrumentoDAO dao = new InstrumentoDAOIMP();
    private final ObservableList<Instrumento> instrumentos = FXCollections.observableArrayList();
    /*Musico*/
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtRut;
    @FXML
    private TextField txtTelefono;
    @FXML
    private TextField txtGmail;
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

        colCod.setCellValueFactory(new PropertyValueFactory<>("Codigo Orden"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("Estado"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("Marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("Modelo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("Tipo"));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("Musico"));

        CmbInst.setOnAction(e -> actualizarCamposPorTipo());
        actualizarCamposPorTipo();

        tabla.setItems(instrumentos);
        cargarTabla();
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
    try{
        int rut = Integer.parseInt(txtRut.getText());
        int telefono = Integer.parseInt(txtTelefono.getText());
        String gmail = txtGmail.getText();
        String nombre = txtNombre.getText();
        Musico musico= new Musico(rut,nombre,telefono,gmail);

        Instrumento ins= crearInstrumento();
        musico.agregarInstrumento(ins);

        dao.guardarMusico(musico);
        dao.guardarInstrumento(ins,musico.getRut());
        cargarTabla();
        limpiarFormulario();
        error.setText("Instrumento agregado correctamente");
    }catch (NumberFormatException e){
        error.setText(e.getMessage());
    }
    catch(IllegalArgumentException e){
        error.setText(e.getMessage());
    }catch (SQLException e){
        error.setText(e.getMessage());
    }
    }

    public void onEliminar(ActionEvent actionEvent) {
    error.setText("");
    Instrumento selec=tabla.getSelectionModel().getSelectedItem();
    if(selec==null){
        error.setText("Seleccione un Instrumento para eliminar");
        return;
    }
        try{
            dao.eliminarInstrumento(selec.getCodigoOrden());
            cargarTabla();
            error.setText("Instrumento eliminado con exito");
        }catch(SQLException e){
            error.setText(e.getMessage());
        }
    }

    public void onEditar(ActionEvent actionEvent) {
    error.setText("");
    Instrumento selecEd=tabla.getSelectionModel().getSelectedItem();
    if(selecEd==null){
        error.setText("Seleccione un Instrumento para editar");
        return;
    }
    try {
        Instrumento act= crearInstrumento();
        dao.actualizarInstrumento(act);
        cargarTabla();
        limpiarFormulario();
        error.setText("Instrumento actualizado correctamente");
    }catch(SQLException e){
        error.setText(e.getMessage());
    }catch (NumberFormatException e){
        error.setText(e.getMessage());
    }catch (IllegalArgumentException e){
        error.setText("Algo ha salido mal con la actualizacion del instrumento");
    }
    }


    private Instrumento crearInstrumento() {
        String tipo = CmbInst.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Debes seleccionar un tipo de instrumento.");
        }
        String codigo = txtCodigo.getText().trim();
        String marca = txtMarca.getText().trim();
        String modelo = txtModelo.getText().trim();
        int anio = Integer.parseInt(txtAnfab.getText().trim());

        if (tipo.equals("Guitarra Electrica")) {
            int cuerdas = Integer.parseInt(txtCatncug.getText().trim());
            String puente = CmbTipPuen.getValue();
            if (puente == null) {
                throw new IllegalArgumentException("Selecciona el tipo de puente.");
            }
            return new GuitarraElectrica(codigo, marca, modelo, anio, cuerdas, puente);
        } else if (tipo.equals("Bajo Electrico")) {
            int cuerdas = Integer.parseInt(txtCatncub.getText().trim());
            String circuito = CmbTipCirc.getValue();
            if (circuito == null) {
                throw new IllegalArgumentException("Selecciona el tipo de circuito.");
            }
            return new BajoElectrico(codigo, marca, modelo, anio, circuito, cuerdas);
        } else {
            String madera = txtMadera.getText().trim();
            boolean cambioCejuela = chkCambioCej.isSelected();
            return new InstrumentoAcustico(codigo, marca, modelo, anio, madera, cambioCejuela);
        }
    }
    private void limpiarFormulario() {
        CmbInst.setValue(null);
        txtCodigo.clear();
        txtMarca.clear();
        txtModelo.clear();
        txtAnfab.clear();
        txtCatncug.clear();
        CmbTipPuen.setValue(null);
        txtCatncub.clear();
        CmbTipCirc.setValue(null);
        txtMadera.clear();
        chkCambioCej.setSelected(false);
    }

    private void cargarTabla() {
        try {
            instrumentos.setAll(dao.listarTodos());
        } catch (SQLException e) {
            error.setText("Error al cargar datos: " + e.getMessage());
        }
    }
}
