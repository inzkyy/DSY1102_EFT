package Modelo;

public class BajoElectrico extends Instrumento implements Garantizable {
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
       if (circuito==null||circuito.isEmpty()){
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

    @Override
    public int calcularDiasGarantia() {
        int dias= 30;
        if (cantCuerdas>4){
            dias+=15;
        }
        return dias;
    }


    @Override
    public String resumenTec() {
        return "Bajo Electrico:"+"Cantidad Cuerdas: " + getCantCuerdas() + " Tipo Circuito: " + getCircuito()+" Dias Garantia: " + calcularDiasGarantia()+" Costo Estimado: "+calcularCostoEstimado();
    }


    @Override
    public double calcularCostoEstimado() {
        double costobajo= 40000;
        if (cantCuerdas>4){
            costobajo+=5000;
        }
        return costobajo;
    }
}
