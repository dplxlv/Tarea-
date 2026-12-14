package modelo;

import contratos.*;

public class Foca extends Mamifero implements Nadador, Buceador {

    public Foca(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, "Variable");
    }

    public Foca(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Gruñido");
    }

    @Override
    public Foca copia() {
        return new Foca(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoPelaje());
    }

    @Override
    public void nadar() {
        actividad("nadar", 10);
    }

    @Override
    public void bucear() {
        actividad("bucear", 18);
    }
}
