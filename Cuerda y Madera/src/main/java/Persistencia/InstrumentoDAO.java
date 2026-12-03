package Persistencia;

import Modelo.Instrumento;
import Modelo.Musico;

import java.sql.SQLException;
import java.util.List;

public interface InstrumentoDAO {
    void guardarMusico(Musico musico) throws SQLException;
    void guardarInstrumento(Instrumento instrumento, String rutMusico) throws SQLException;
    List<Instrumento> listarTodos() throws SQLException;
    void eliminarInstrumento(String codigoOrden) throws SQLException;
    void actualizarInstrumento(Instrumento instrumento, String nombre) throws SQLException;
}
