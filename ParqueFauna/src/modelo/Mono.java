package modelo;

import contratos.*;

public class Mono extends Mamifero implements Caminante, Trepador {

    public Mono(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, "Variable");
    }

    public Mono(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Chillido");
    }

    @Override
    public Mono copia() {
        return new Mono(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }

    @Override
    public void caminar() {
        actividad("caminar", 5);
    }

    @Override
    public void trepar() {
        actividad("trepar", 12);
    }
}
