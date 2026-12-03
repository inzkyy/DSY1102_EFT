package Persistencia;

import Modelo.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InstrumentoDAOIMP implements InstrumentoDAO {
    @Override
    public void guardarMusico(Musico musico) throws SQLException {
        String sql = "INSERT IGNORE INTO MUSICO (rut, nombre, telefono, gmail) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, musico.getRut());
            st.setString(2, musico.getNombre());
            st.setInt(3, musico.getTelefono());
            st.setString(4, musico.getGmail());
            st.executeUpdate();
        }
    }

    @Override
    public void guardarInstrumento(Instrumento instrumento, String rutMusico) throws SQLException {

        String sql = "INSERT INTO instrumento (codigo_orden, rut_musico, tipo_instrumento, marca, modelo, anio_fabricacion, costo_estimado, cant_cuerdas, tipo_puente, circuito, madera, cambio_cejuela)" +
                " VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {
            String consulta = "SELECT codigo_orden FROM instrumento WHERE rut_musico = ?";
            int cantidad = 0;

            try (PreparedStatement ps = conn.prepareStatement(consulta)) {
                ps.setString(1, rutMusico);

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        cantidad++;
                    }
                }
            }
            if (cantidad >= 4) {
                throw new SQLException("Este musico ya tiene el maximo de 4 instrumentos en el taller.");
            }

            st.setString(1, instrumento.getCodigoOrden());
            st.setString(2, rutMusico);
            st.setString(4, instrumento.getMarca());
            st.setString(5, instrumento.getModelo());
            st.setInt(6, instrumento.getAnioFabricacion());
            st.setDouble(7, instrumento.calcularCostoEstimado());

            if (instrumento instanceof GuitarraElectrica) {
                GuitarraElectrica g = (GuitarraElectrica) instrumento;
                st.setString(3, "Guitarra Electrica");
                st.setInt(8, g.getCantCuerdas());
                st.setString(9, g.getTipoPuente());
                st.setString(10, null);
                st.setString(11, null);
                st.setBoolean(12, false);

            } else if (instrumento instanceof BajoElectrico) {
                BajoElectrico b = (BajoElectrico) instrumento;
                st.setString(3, "Bajo Electrico");
                st.setInt(8, b.getCantCuerdas());
                st.setString(9, null);
                st.setString(10, b.getCircuito());
                st.setString(11, null);
                st.setBoolean(12, false);

            } else if (instrumento instanceof InstrumentoAcustico) {
                InstrumentoAcustico a = (InstrumentoAcustico) instrumento;
                st.setString(3, "Instrumento Acustico");
                st.setInt(8, 0);
                st.setString(9, null);
                st.setString(10, null);
                st.setString(11, a.getMadera());
                st.setBoolean(12, a.isCambioCejuela());
            }

            st.executeUpdate();
        }
    }

    @Override
    public List<Instrumento> listarTodos() throws SQLException {
        List<Instrumento> instrumentos = new ArrayList<>();

        String sql = "SELECT * FROM instrumento";
        String sqlMusico = "SELECT nombre FROM MUSICO WHERE rut = ?";
        try (
                Connection cn = ConexionBD.getConnection();
                Statement st = cn.createStatement();
                ResultSet rs = st.executeQuery(sql);
                PreparedStatement psMusico = cn.prepareStatement(sqlMusico);
        ) {

            while (rs.next()) {

                String codigo = rs.getString("codigo_orden");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                int anio = rs.getInt("anio_fabricacion");
                String tipo = rs.getString("tipo_instrumento");

                String rutMusico = rs.getString("rut_musico");

                psMusico.setString(1, rutMusico);

                String nombreMusico = null;

                try (ResultSet rsMusico = psMusico.executeQuery()) {
                    if (rsMusico.next()) {
                        nombreMusico = rsMusico.getString("nombre");
                    }
                }

                if (tipo.equals("Guitarra Electrica")) {

                    int cantidadCuerdas = rs.getInt("cant_cuerdas");
                    String puente = rs.getString("tipo_puente");

                    GuitarraElectrica ge1 = new GuitarraElectrica(
                            codigo, marca, modelo, anio,
                            cantidadCuerdas, puente
                    );

                    ge1.setNombreMusico(nombreMusico);
                    ge1.setRutMusico(rutMusico);
                    instrumentos.add(ge1);

                } else if (tipo.equals("Bajo Electrico")) {

                    String circuito = rs.getString("circuito");
                    int cantidadCuerdas = rs.getInt("cant_cuerdas");

                    BajoElectrico be1 = new BajoElectrico(
                            codigo, marca, modelo, anio,
                            circuito, cantidadCuerdas
                    );

                    be1.setNombreMusico(nombreMusico);
                    be1.setRutMusico(rutMusico);
                    instrumentos.add(be1);

                } else if (tipo.equals("Instrumento Acustico")) {

                    String madera = rs.getString("madera");
                    boolean cambioCej = rs.getBoolean("cambio_cejuela");

                    InstrumentoAcustico ia1 = new InstrumentoAcustico(
                            codigo, marca, modelo, anio,
                            madera, cambioCej
                    );

                    ia1.setNombreMusico(nombreMusico);
                    ia1.setRutMusico(rutMusico);
                    instrumentos.add(ia1);
                }
            }

        } catch (SQLException e) {
            throw new SQLException(e.getMessage());
        }

        return instrumentos;
    }

    @Override
    public void eliminarInstrumento(String codigoOrden) throws SQLException {
        String sql= "DELETE FROM instrumento WHERE codigo_orden = ?";
        try(Connection cn= ConexionBD.getConnection();
            PreparedStatement st = cn.prepareStatement(sql);){
            st.setString(1, codigoOrden);
            st.executeUpdate();
        }catch (SQLException e){
            throw new SQLException(e.getMessage());
        }
    }

    @Override
    public void actualizarInstrumento(Instrumento instrumento, String nombre) throws SQLException {
        Musico musico = new Musico(null, nombre, 0, "");
        musico.setNombre(nombre);

        String sqlMusico = "UPDATE MUSICO SET nombre = ? WHERE rut = ?";
        String sql = "UPDATE instrumento SET " +
                "tipo_instrumento = ?, marca = ?, modelo = ?, anio_fabricacion = ?, costo_estimado = ?, " +
                "cant_cuerdas = ?, tipo_puente = ?, circuito = ?, madera = ?, cambio_cejuela = ?, rut_musico = ? " +
                "WHERE codigo_orden = ?";

        try (Connection cn = ConexionBD.getConnection()) {

            if (instrumento.getRutMusico() != null && !instrumento.getRutMusico().isBlank()
                    && nombre != null && !nombre.isBlank()) {
                try (PreparedStatement psMusico = cn.prepareStatement(sqlMusico)) {
                    psMusico.setString(1, musico.getNombre().trim());
                    psMusico.setString(2, instrumento.getRutMusico().trim());
                    psMusico.executeUpdate();
                }
            }

            try (PreparedStatement st = cn.prepareStatement(sql)) {
                st.setString(2, instrumento.getMarca());
                st.setString(3, instrumento.getModelo());
                st.setInt(4, instrumento.getAnioFabricacion());
                st.setDouble(5, instrumento.calcularCostoEstimado());

                if (instrumento instanceof GuitarraElectrica) {
                    GuitarraElectrica g = (GuitarraElectrica) instrumento;
                    st.setInt(6, g.getCantCuerdas());
                    st.setString(7, g.getTipoPuente());
                    st.setString(8, null);
                    st.setString(9, null);
                    st.setBoolean(10, false);
                    st.setString(11, g.getRutMusico());
                } else if (instrumento instanceof BajoElectrico) {
                    BajoElectrico b = (BajoElectrico) instrumento;
                    st.setInt(6, b.getCantCuerdas());
                    st.setString(7, null);
                    st.setString(8, b.getCircuito());
                    st.setString(9, null);
                    st.setBoolean(10, false);
                    st.setString(11, b.getRutMusico());
                } else if (instrumento instanceof InstrumentoAcustico) {
                    InstrumentoAcustico i = (InstrumentoAcustico) instrumento;
                    st.setInt(6, 0);
                    st.setString(7, null);
                    st.setString(8, null);
                    st.setString(9, i.getMadera());
                    st.setBoolean(10, i.isCambioCejuela());
                    st.setString(11, i.getRutMusico());
                }

                st.setString(12, instrumento.getCodigoOrden());

                if (instrumento instanceof GuitarraElectrica) {
                    st.setString(1, "Guitarra Electrica");
                } else if (instrumento instanceof BajoElectrico) {
                    st.setString(1, "Bajo Electrico");
                } else {
                    st.setString(1, "Instrumento Acustico");
                }

                st.executeUpdate();
            }
        }
    }
}
