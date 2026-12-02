package Modelo;

public abstract class Instrumento {
    private String codigoOrden;
    private String marca;
    private String modelo;
    private int anioFabricacion;

    public Instrumento(String codigoOrden, String marca, String modelo, int anioFabricacion) {
        this.codigoOrden = codigoOrden;
        this.marca = marca;
        this.modelo = modelo;
        this.anioFabricacion = anioFabricacion;
    }

    public String getCodigoOrden() {
        return codigoOrden;
    }

    public void setCodigoOrden(String codigoOrden) {
       if (codigoOrden == null||codigoOrden.isEmpty()) {
           throw new IllegalArgumentException("El codigo de orden no puede estar vacio");
       }
        this.codigoOrden = codigoOrden;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null||marca.isEmpty()) {
            throw new IllegalArgumentException("La Marca no puede estar vacia");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null||modelo.isEmpty()) {
            throw new IllegalArgumentException("El Modelo no puede estar vacio");
        }
        this.modelo = modelo;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
       if (anioFabricacion < 1900|| anioFabricacion > 2026) {
           throw new IllegalArgumentException("Ingrese un año de fabricacion entre 1900 y 2026");
       }
        this.anioFabricacion = anioFabricacion;
    }

    public abstract double calcularCostoEstimado();
}
