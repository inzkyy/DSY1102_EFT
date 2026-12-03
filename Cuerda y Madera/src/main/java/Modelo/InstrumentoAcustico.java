package Modelo;

public class InstrumentoAcustico extends Instrumento implements Garantizable {
    private String madera;
    private boolean cambioCejuela;

    public InstrumentoAcustico(String codigoOrden, String marca, String modelo, int anioFabricacion, String madera, boolean cambioCejuela) {
        super(codigoOrden, marca, modelo, anioFabricacion);
        this.madera = madera;
        this.cambioCejuela = cambioCejuela;
    }

    public String getMadera() {
        return madera;
    }

    public void setMadera(String madera) {
        if (madera == null || madera.trim().isEmpty()) {
            throw new IllegalArgumentException("Debes ingresar el tipo de madera.");
        }
        this.madera = madera;
    }

    public boolean isCambioCejuela() {
        return cambioCejuela;
    }

    public void setCambioCejuela(boolean cambioCejuela) {
        this.cambioCejuela = cambioCejuela;
    }


    @Override
    public int calcularDiasGarantia() {
        return 30;
    }

    @Override
    public String resumenTec() {
        return "Instrumento Acustico: "+"Madera: "+getMadera()+" Cambio Cejuela:"+ isCambioCejuela()+" Dias Garantia: " + calcularDiasGarantia()+" Costo Estimado: "+calcularCostoEstimado();
    }

    @Override
    public double calcularCostoEstimado() {
        double costo = 30000;
        if (cambioCejuela) {
            costo += 5000;
        }
        return costo;
    }
}
