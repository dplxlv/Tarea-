package modelo;

import contratos.*;

public class Jaguar extends Mamifero implements Nadador, Caminante, Trepador, Corredor {

    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, "Variable");
    }

    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Rugido");
    }

    @Override
    public Jaguar copia() {
        return new Jaguar(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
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
    public void trepar() {
        actividad("trepar", 12);
    }

    @Override
    public void correr() {
        actividad("correr", 20);
    }
}
