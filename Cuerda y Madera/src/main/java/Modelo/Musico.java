package Modelo;

import java.util.ArrayList;
import java.util.List;

public class Musico {
    private int rut;
    private String nombre;
    private int telefono;
    private String gmail;
    private List<Instrumento> instrumentos = new ArrayList<>();

    public Musico(int rut, String nombre, int telefono, String gmail) {
        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
        this.gmail = gmail;
    }
    public void agregarInstrumento(Instrumento instrumento) {
        if (instrumento == null) {
            throw new IllegalArgumentException("El instrumento no puede ser nulo.");
        }
        if (instrumentos.size() >= 4) {
            throw new IllegalArgumentException("El músico ya alcanzó el límite de 4 instrumentos.");
        }
        instrumentos.add(instrumento);
    }

    public List<Instrumento> getInstrumentos() {
        return getInstrumentos();
    }

    public int getRut() {
        return rut;
    }

    public void setRut(int rut) {
        if (rut > 9 || rut < 9) {
            throw new IllegalArgumentException("El rut no puede superar los 9 numeros o ser 0");
        }
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.isBlank() || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        if (telefono > 9 || telefono < 9) {
            throw new IllegalArgumentException("El numero telefonico no puede tener menos de 9 numeros");
        }
        this.telefono = telefono;
    }

    public String getGmail() {
        return gmail;
    }

    public void setGmail(String gmail) {
        if (gmail.isBlank() || gmail.isEmpty()) {
            throw new IllegalArgumentException("El gmail no puede estar vacio");
        }
        this.gmail = gmail;
    }
}
