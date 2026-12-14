package modelo;

import contratos.*;

public class Gato extends Mamifero implements Caminante, Trepador, Corredor {

    public Gato(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, "Variable");
    }

    public Gato(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Maullido");
    }

    @Override
    public Gato copia() {
        return new Gato(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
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
