package Modelo;

public abstract class Instrumento implements Garantizable {
    private String codigoOrden;
    private String marca;
    private String modelo;
    private int anioFabricacion;
    private String nombreMusico;
    private String rutMusico;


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
        if (anioFabricacion < 1900 || anioFabricacion > 2026) {
            throw new IllegalArgumentException("El año de fabricación debe estar entre 1900 y 2026.");
        }
        this.anioFabricacion = anioFabricacion;
    }

    public abstract double calcularCostoEstimado();

    public abstract String resumenTec();
    public String getTipo() {
        if (this instanceof GuitarraElectrica) {
            return "Guitarra Eléctrica";
        } else if (this instanceof BajoElectrico) {
            return "Bajo Eléctrico";
        } else if (this instanceof InstrumentoAcustico) {
            return "Instrumento Acústico";
        }
        return "Desconocido";

    }
    public String getNombreMusico() {
        return nombreMusico;
    }

    public void setNombreMusico(String nombreMusico) {
        this.nombreMusico = nombreMusico;
    }

    public String getRutMusico() {
        return rutMusico;
    }

    public void setRutMusico(String rutMusico) {
        this.rutMusico = rutMusico;
    }
}
