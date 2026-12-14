package modelo;

import contratos.*;

public class Avestruz extends Ave implements Caminante, Corredor {

    public Avestruz(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, 1.0);
    }

    public Avestruz(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Gruñido");
    }

    @Override
    public Avestruz copia() {
        return new Avestruz(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getEnvergaduraAlas());
    }

    @Override
    public void caminar() {
        actividad("caminar", 5);
    }

    @Override
    public void correr() {
        actividad("correr", 20);
    }
}
