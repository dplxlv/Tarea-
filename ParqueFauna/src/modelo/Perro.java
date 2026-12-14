package modelo;

import contratos.*;

public class Perro extends Mamifero implements Nadador, Caminante, Corredor {

    public Perro(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, "Variable");
    }

    public Perro(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Ladrido");
    }

    @Override
    public Perro copia() {
        return new Perro(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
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
    public void correr() {
        actividad("correr", 20);
    }
}
