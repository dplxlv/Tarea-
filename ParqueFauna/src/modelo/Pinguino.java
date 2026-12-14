package modelo;

import contratos.*;

public class Pinguino extends Ave implements Nadador, Caminante, Buceador {

    public Pinguino(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, 1.0);
    }

    public Pinguino(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Graznido");
    }

    @Override
    public Pinguino copia() {
        return new Pinguino(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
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
