package modelo;

import contratos.*;

public class Pulpo extends Invertebrado implements Nadador, Buceador {

    public Pulpo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, "Blando");
    }

    public Pulpo(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoCuerpo) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, tipoCuerpo);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Sin vocalización");
    }

    @Override
    public Pulpo copia() {
        return new Pulpo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTipoCuerpo());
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
