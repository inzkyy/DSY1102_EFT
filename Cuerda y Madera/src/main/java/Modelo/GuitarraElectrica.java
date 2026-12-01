package Modelo;

public class GuitarraElectrica extends Instrumento {
    private int cantCuerdas;
    private String tipoPuente;

    public GuitarraElectrica(String codigoOrden, String marca, String modelo, int anioFabricacion, int cantCuerdas, String tipoPuente) {
        super(codigoOrden, marca, modelo, anioFabricacion);
        this.cantCuerdas = cantCuerdas;
        this.tipoPuente = tipoPuente;
    }


    public int getCantCuerdas() {
        return cantCuerdas;
    }

    public void setCantCuerdas(int cantCuerdas) {
        if (cantCuerdas <6 || cantCuerdas > 8){
            throw new IllegalArgumentException("La cantidad de cuerdas debe ser entre 6 y 8");
        }
        this.cantCuerdas = cantCuerdas;
    }

    public String getTipoPuente() {
        return tipoPuente;
    }

    public void setTipoPuente(String tipoPuente) {
        if(tipoPuente.isBlank()||tipoPuente == null){
            throw new IllegalArgumentException("El tipo de puente no puede estar vacio");
        }
        this.tipoPuente = tipoPuente;
    }
}
