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
            st.setInt(1, musico.getRut());
            st.setString(2, musico.getNombre());
            st.setInt(3, musico.getTelefono());
            st.setString(4, musico.getGmail());
            st.executeUpdate();
        }
    }

    @Override
    public void guardarInstrumento(Instrumento instrumento, int rutMusico) throws SQLException {
        String sql="INSERT INTO instrumento ((codigo_orden, rut_musico, tipo_instrumento, marca, modelo, anio_fabricacion, costo_estimado, cant_cuerdas, tipo_puente, circuito, madera, cambio_cejuela))"+
                " VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setString(1, instrumento.getCodigoOrden());
            st.setInt(2, rutMusico);
            st.setString(4, instrumento.getMarca());
            st.setString(5, instrumento.getModelo());
            st.setInt(6, instrumento.getAnioFabricacion());
            st.setDouble(7, instrumento.calcularCostoEstimado());

            if (instrumento instanceof GuitarraElectrica) {
                GuitarraElectrica g = (GuitarraElectrica) instrumento;
                st.setString(3, "GUITARRA_ELECTRICA");
                st.setInt(8, g.getCantCuerdas());
                st.setString(9, g.getTipoPuente());
                st.setString(10, null);
                st.setString(11, null);
                st.setBoolean(12, false);
            } else if (instrumento instanceof BajoElectrico) {
                BajoElectrico b = (BajoElectrico) instrumento;
                st.setString(3, "BAJO_ELECTRICO");
                st.setInt(8, b.getCantCuerdas());
                st.setString(9, null);
                st.setString(10, b.getCircuito());
                st.setString(11, null);
                st.setBoolean(12, false);
            } else if (instrumento instanceof InstrumentoAcustico) {
                InstrumentoAcustico a = (InstrumentoAcustico) instrumento;
                st.setString(3, "INSTRUMENTO_ACUSTICO");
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
    List<Instrumento> instrumentos = new ArrayList<Instrumento>();
        String sql = "select * from instrumentos";
        try(
                Connection cn=  ConexionBD.getConnection();
                Statement st = cn.createStatement();
                ResultSet rs = st.executeQuery(sql);
                ){
            while (rs.next()){
                String codigo = rs.getString("Codigo");
                String marca = rs.getString("Marca");
                String modelo = rs.getString("Modelo");
                int anio = rs.getInt("Año Fabricacion");

                if (rs.getInt("id_tipo") == 1) {
                    int cantidadCuerdas= rs.getInt("Cantidad Cuerdas");
                    String puente = rs.getString("Tipo Puente");

                    GuitarraElectrica ge1= new GuitarraElectrica(codigo,marca, modelo,anio,cantidadCuerdas,puente);
                    instrumentos.add(ge1);
                }else if (rs.getInt("id_tipo") == 2) {
                    String circuito = rs.getString("Circuito");
                    int cantidadCuerdas= rs.getInt("Cantidad Cuerdas");

                    BajoElectrico be1= new BajoElectrico(codigo, marca, modelo, anio, circuito, cantidadCuerdas);
                    instrumentos.add(be1);
                }else if (rs.getInt("id_tipo") == 3) {
                    String madera = rs.getString("Madera");
                    boolean cambioCej= rs.getBoolean("CambioCej");

                    InstrumentoAcustico ia1= new InstrumentoAcustico(codigo,marca,modelo,anio,madera,cambioCej);
                    instrumentos.add(ia1);
                }
            }
        }catch (SQLException e){
            throw new SQLException(e.getMessage());
        }
        return instrumentos;
    }

    @Override
    public void eliminarInstrumento(String codigoOrden) throws SQLException {
        String sql= "DELETE FROM instrumentes WHERE Codigo = ?";
        try(Connection cn= ConexionBD.getConnection();
            PreparedStatement st = cn.prepareStatement(sql);){
            st.setString(1, codigoOrden);
            st.executeUpdate();
        }catch (SQLException e){
            throw new SQLException(e.getMessage());
        }
    }

    @Override
    public void actualizarInstrumento(Instrumento instrumento) throws SQLException {
        String sql ="UPDATE instrumento SET"+
                "marca = ?, modelo = ?, anio_fabricacion = ?, costo_estimado = ?" +
                "cant_cuerdas = ?, tipo_puente = ?, circuito = ?, madera = ?, cambio_cejuela = ?" +
                "WHERE codigo_orden = ?";

        try(Connection cn= ConexionBD.getConnection();
        PreparedStatement st = cn.prepareStatement(sql);){
            st.setString(1, instrumento.getMarca());
            st.setString(2, instrumento.getModelo());
            st.setInt(3, instrumento.getAnioFabricacion());
            st.setDouble(4,instrumento.calcularCostoEstimado());

            if (instrumento instanceof GuitarraElectrica) {
                GuitarraElectrica g = (GuitarraElectrica) instrumento;
                st.setInt(5,g.getCantCuerdas());
                st.setString(6,g.getTipoPuente());
                st.setString(7,null);
                st.setString(8,null);
                st.setBoolean(9,false);
            }else if (instrumento instanceof BajoElectrico) {
                BajoElectrico b = (BajoElectrico) instrumento;
                st.setInt(5,b.getCantCuerdas());
                st.setString(6,null);
                st.setString(7,b.getCircuito());
                st.setString(8,null);
                st.setBoolean(9,false);
            }else if (instrumento instanceof InstrumentoAcustico) {
                InstrumentoAcustico i = (InstrumentoAcustico) instrumento;
                st.setInt(5,0);
                st.setString(6,null);
                st.setString(7,null);
                st.setString(8,i.getMadera());
                st.setBoolean(9,i.isCambioCejuela());
            }
            st.setString(10, instrumento.getCodigoOrden());
            st.executeUpdate();
        }
    }
}
