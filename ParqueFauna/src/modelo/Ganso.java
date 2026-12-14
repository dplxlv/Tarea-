package modelo;

import contratos.*;

public class Ganso extends Ave implements Volador, Nadador, Caminante {

    public Ganso(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, 1.0);
    }

    public Ganso(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Graznido");
    }

    @Override
    public Ganso copia() {
        return new Ganso(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }

    @Override
    public void volar() {
        actividad("volar", 15);
    }

    @Override
    public void nadar() {
        actividad("nadar", 10);
    }

    @Override
    public void caminar() {
        actividad("caminar", 5);
    }
}
