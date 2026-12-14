package modelo;

import contratos.*;

public class Elefante extends Mamifero implements Nadador, Caminante {

    public Elefante(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, "Variable");
    }

    public Elefante(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Barrito");
    }

    @Override
    public Elefante copia() {
        return new Elefante(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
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
