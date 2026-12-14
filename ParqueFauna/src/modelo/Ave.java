package modelo;

public abstract class Ave extends Animal {

    private double envergaduraAlas;

    public Ave(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setEnvergaduraAlas(envergaduraAlas);
    }

    public double getEnvergaduraAlas() {
        return envergaduraAlas;
    }

    public void setEnvergaduraAlas(double v) {
        if (!Double.isFinite(v) || v <= 0)throw new IllegalArgumentException("Atributo inválido");
        envergaduraAlas = v;
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ave";
    }
}
