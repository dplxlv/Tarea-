package modelo;

import contratos.*;

public class TortugaTerrestre extends Reptil implements Caminante {

    public TortugaTerrestre(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        this(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, 25.0);
    }

    public TortugaTerrestre(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Siseo");
    }

    @Override
    public TortugaTerrestre copia() {
        return new TortugaTerrestre(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getCantidadAlimentos(), getTemperaturaCorporal());
    }

    @Override
    public void caminar() {
        actividad("caminar", 5);
    }
}
