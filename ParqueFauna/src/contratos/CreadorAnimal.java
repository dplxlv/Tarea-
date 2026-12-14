package contratos;

import modelo.Animal;

@FunctionalInterface
public interface CreadorAnimal {

    Animal crear(int id, String nombre, int edad,
                 double peso, int energia, String habitat,
                 int cantidadAlimentos);
}