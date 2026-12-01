package Modelo;

public class BajoElectrico extends Instrumento {
    private String circuito;
    private int cantCuerdas;

    public BajoElectrico(String codigoOrden, String marca, String modelo, int anioFabricacion, String circuito, int cantCuerdas) {
        super(codigoOrden, marca, modelo, anioFabricacion);
        this.circuito = circuito;
        this.cantCuerdas = cantCuerdas;
    }

    public String getCircuito() {
        return circuito;
    }

    public void setCircuito(String circuito) {
       if (circuito.isEmpty()||circuito==null){
           throw new IllegalArgumentException("El circuito no puede estar vacio");
       }
        this.circuito = circuito;
    }

    public int getCantCuerdas() {
        return cantCuerdas;
    }

    public void setCantCuerdas(int cantCuerdas) {
        if (cantCuerdas<4||cantCuerdas>6){
            throw new IllegalArgumentException("La cantidad de cuerdas debe estar entre 4 y 6");
        }
        this.cantCuerdas = cantCuerdas;
    }
}
