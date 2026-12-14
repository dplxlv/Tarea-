package modelo;

import contratos.*;

public class Guepardo extends Mamifero implements Caminante, Corredor {

    public Guepardo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, "Variable");
    }

    public Guepardo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Chirrido");
    }

    @Override
    public Guepardo copia() {
        return new Guepardo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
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
