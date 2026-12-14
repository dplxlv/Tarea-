package modelo;

import contratos.*;

public class Cocodrilo extends Reptil implements Nadador, Caminante, Buceador {

    public Cocodrilo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, 25.0);
    }

    public Cocodrilo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Gruñido");
    }

    @Override
    public Cocodrilo copia() {
        return new Cocodrilo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTemperaturaCorporal());
    }

    @Override
    public void nadar() {
        actividad("nadar", 10);
    }

    @Override
    public void caminar() {
        actividad("caminar", 5);
    }

    @Override
    public void bucear() {
        actividad("bucear", 18);
    }
}
