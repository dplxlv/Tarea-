package modelo;

import contratos.*;

public class Koala extends Mamifero implements Caminante, Trepador {

    public Koala(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, "Variable");
    }

    public Koala(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Gruñido");
    }

    @Override
    public Koala copia() {
        return new Koala(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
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
