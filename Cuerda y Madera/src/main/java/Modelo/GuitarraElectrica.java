package Modelo;

public class GuitarraElectrica extends Instrumento implements Garantizable{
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
        if(tipoPuente == null||tipoPuente.isBlank()){
            throw new IllegalArgumentException("El tipo de puente no puede estar vacio");
        }
        this.tipoPuente = tipoPuente;
    }

    @Override
    public int calcularDiasGarantia() {
        int dias= 30;
        if(cantCuerdas>6){
            dias+=20;
        }
        return dias;
    }

    @Override
    public String resumenTec() {
        return "Guitarra Electrica:Cantidad Cuerdas: " + getCantCuerdas() + " Tipo Puente: " + getTipoPuente()+" Dias Garantia: " + calcularDiasGarantia()+" Costo Estimado: "+calcularCostoEstimado();
    }

    @Override
    public double calcularCostoEstimado() {
        double costo = 38000;
        if(cantCuerdas>6){
            costo += 4000;
        }
        return costo;
    }
}
