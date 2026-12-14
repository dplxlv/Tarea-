package modelo;

import contratos.*;

public class Caballo extends Mamifero implements Caminante, Corredor {

    public Caballo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, "Variable");
    }

    public Caballo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Relincho");
    }

    @Override
    public Caballo copia() {
        return new Caballo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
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
