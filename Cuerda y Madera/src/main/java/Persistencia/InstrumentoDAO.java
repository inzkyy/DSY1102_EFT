package Persistencia;

import Modelo.Instrumento;
import Modelo.Musico;

import java.sql.SQLException;
import java.util.List;

public interface InstrumentoDAO {
    void guardarMusico(Musico musico) throws SQLException;
    void guardarInstrumento(Instrumento instrumento, int rutMusico) throws SQLException;
    List<Instrumento> listarTodos() throws SQLException;
    void eliminarInstrumento(String codigoOrden) throws SQLException;
    void actualizarInstrumento(Instrumento instrumento) throws SQLException;
}
