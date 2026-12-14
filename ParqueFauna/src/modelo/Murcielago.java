package modelo;

import contratos.*;

public class Murcielago extends Mamifero implements Volador, Trepador {

    public Murcielago(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, "Variable");
    }

    public Murcielago(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Chillido");
    }

    @Override
    public Murcielago copia() {
        return new Murcielago(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }

    @Override
    public void volar() {
        actividad("volar", 15);
    }

    @Override
    public void trepar() {
        actividad("trepar", 12);
    }
}
