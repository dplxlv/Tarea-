package modelo;

public abstract class Reptil extends Animal {

    private double temperaturaCorporal;

    public Reptil(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setTemperaturaCorporal(temperaturaCorporal);
    }

    public double getTemperaturaCorporal() {
        return temperaturaCorporal;
    }

    public void setTemperaturaCorporal(double v) {
        if (!Double.isFinite(v) || v <= 0)throw new IllegalArgumentException("Atributo inválido");
        temperaturaCorporal = v;
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Reptil";
    }
}
