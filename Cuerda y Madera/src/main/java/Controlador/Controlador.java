package Controlador;

import Modelo.*;
import Persistencia.InstrumentoDAO;
import Persistencia.InstrumentoDAOIMP;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class Controlador {

    private final InstrumentoDAO dao = new InstrumentoDAOIMP();
    private final ObservableList<Instrumento> instrumentos = FXCollections.observableArrayList();
    @FXML
    public Label txtResumen;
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
    public TableColumn <Instrumento, String> colRut;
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

        colCod.setCellValueFactory(new PropertyValueFactory<>("codigoOrden"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombreMusico"));
        colRut.setCellValueFactory(new PropertyValueFactory<>("rutMusico"));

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
        try {
            String rutTexto = txtRut.getText().trim();
            String telefonoTexto = txtTelefono.getText().trim();
            String gmail = txtGmail.getText().trim();
            String nombre = txtNombre.getText().trim();

            if (nombre.length() == 0||nombre.isEmpty()) {
                throw new IllegalArgumentException("El nombre no puede estar vacio");
            }

            if (rutTexto.isEmpty() || telefonoTexto.isEmpty()) {
                error.setText("Debes ingresar RUT y teléfono.");
                return;
            }

            String rut = rutTexto;
            int telefono = Integer.parseInt(telefonoTexto);
            Musico musico = new Musico(rut, nombre, telefono, gmail);

            Instrumento ins = crearInstrumento();
            txtResumen.setText(ins.resumenTec());
            musico.agregarInstrumento(ins);

            dao.guardarMusico(musico);
            dao.guardarInstrumento(ins, musico.getRut());
            cargarTabla();
            limpiarFormulario();
            error.setText("Instrumento agregado correctamente");
        } catch (NumberFormatException e) {
            error.setText("Ingresa números válidos en los campos numéricos.");
        } catch (IllegalArgumentException e) {
            error.setText(e.getMessage());
        } catch (SQLException e) {
            error.setText(e.getMessage());
        }
    }

    public void onEliminar(ActionEvent actionEvent) {
        error.setText("");
        Instrumento selec = tabla.getSelectionModel().getSelectedItem();
        if (selec == null) {
            error.setText("Seleccione un Instrumento para eliminar");
            return;
        }
        try {
            dao.eliminarInstrumento(selec.getCodigoOrden());
            cargarTabla();
            error.setText("Instrumento eliminado con exito");
        } catch (SQLException e) {
            error.setText(e.getMessage());
        }
    }

    public void onEditar(ActionEvent actionEvent) {
        error.setText("");

        Instrumento selecEd = tabla.getSelectionModel().getSelectedItem();

        if (selecEd == null) {
            error.setText("Seleccione un Instrumento para editar");
            return;
        }

        try {
            Instrumento act = crearInstrumento();
            act.setCodigoOrden(selecEd.getCodigoOrden());

            String rut = txtRut.getText().trim();
            if (rut.isEmpty()) {
                rut = selecEd.getRutMusico();
            }
            if (rut == null || rut.isBlank()) {
                error.setText("El RUT del músico no puede estar vacío.");
                return;
            }
            act.setRutMusico(rut);

            dao.actualizarInstrumento(act, txtNombre.getText().trim());

            cargarTabla();
            limpiarFormulario();

            error.setText("Instrumento actualizado correctamente");

        } catch (SQLException e) {
            error.setText(e.getMessage());

        } catch (NumberFormatException e) {
            error.setText("Revisa los campos numéricos.");

        } catch (IllegalArgumentException e) {
            error.setText(e.getMessage());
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
        String anioTexto = txtAnfab.getText().trim();
        String rut = txtRut.getText().trim();
        String tel= txtTelefono.getText().trim();

        if (codigo.isEmpty()|| codigo.length()==0|| codigo.length()>10) {
            throw new IllegalArgumentException("El codigo no puede estar vacio, ni superar los 10 caracteres.");
        }
        if (marca.isEmpty()||marca.length()==0) {
            throw new IllegalArgumentException("La marca no puede estar vacia");
        }

        if (modelo.isEmpty()||modelo.length()==0) {
            throw new IllegalArgumentException("El modelo no puede estar vacio");
        }

        if (tel.length()<9|| tel.length()>9) {
            throw new IllegalArgumentException("El telefono debe ser de 9 digitos");
        }

        if (anioTexto.isEmpty()) {
            throw new IllegalArgumentException("Debes ingresar el año de fabricación.");
        }
        int anio = Integer.parseInt(anioTexto);
        if (anio < 1900 || anio > 2026) {
            throw new IllegalArgumentException("El año de fabricación debe estar entre 1900 y 2026.");
        }
        if (rut.length()<9 || rut.length()>10) {
            throw new IllegalArgumentException("El rut no puede tener menos de 9 caracteres.");
        }

        if (tipo.equals("Guitarra Electrica")) {
            String cuerdasTexto = txtCatncug.getText().trim();
            if (cuerdasTexto.isEmpty()) {
                throw new IllegalArgumentException("Debes ingresar la cantidad de cuerdas.");
            }
            int cuerdas = Integer.parseInt(cuerdasTexto);
            String puente = CmbTipPuen.getValue();
            if (puente == null) {
                throw new IllegalArgumentException("Selecciona el tipo de puente.");
            }
            return new GuitarraElectrica(codigo, marca, modelo, anio, cuerdas, puente);
        } else if (tipo.equals("Bajo Electrico")) {
            String cuerdasTexto = txtCatncub.getText().trim();
            if (cuerdasTexto.isEmpty()) {
                throw new IllegalArgumentException("Debes ingresar la cantidad de cuerdas.");
            }
            int cuerdas = Integer.parseInt(cuerdasTexto);
            String circuito = CmbTipCirc.getValue();
            if (circuito == null) {
                throw new IllegalArgumentException("Selecciona el tipo de circuito.");
            }
            return new BajoElectrico(codigo, marca, modelo, anio, circuito, cuerdas);
        }else {
            String madera = txtMadera.getText().trim();
            if (madera.isEmpty()) {
                throw new IllegalArgumentException("Debes ingresar el tipo de madera.");
            }
            boolean cambioCejuela = chkCambioCej.isSelected();
            return new InstrumentoAcustico(codigo, marca, modelo, anio, madera, cambioCejuela);
        }
    }
    private void limpiarFormulario() {
        CmbInst.setValue(null);
        txtNombre.clear();
        txtGmail.clear();
        txtTelefono.clear();
        txtRut.clear();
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
            tabla.setItems(instrumentos);
        } catch (SQLException e) {
            error.setText("Error al cargar tabla: " + e.getMessage());
        }
    }
}
