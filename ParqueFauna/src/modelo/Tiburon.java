package modelo;

import contratos.*;

public class Tiburon extends Pez implements Nadador, Buceador {

    public Tiburon(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, "Salada");
    }

    public Tiburon(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoAgua);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Sin vocalización");
    }

    @Override
    public Tiburon copia() {
        return new Tiburon(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoAgua());
    }

    @Override
    public void nadar() {
        actividad("nadar", 10);
    }

    @Override
    public void bucear() {
        actividad("bucear", 18);
    }
}
