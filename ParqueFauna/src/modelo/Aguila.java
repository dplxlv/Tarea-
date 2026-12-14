package modelo;

import contratos.*;

public class Aguila extends Ave implements Volador, Caminante {

    public Aguila(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, 1.0);
    }

    public Aguila(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Chillido");
    }

    @Override
    public Aguila copia() {
        return new Aguila(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }

    @Override
    public void volar() {
        actividad("volar", 15);
    }

    @Override
    public void caminar() {
        actividad("caminar", 5);
    }
}
