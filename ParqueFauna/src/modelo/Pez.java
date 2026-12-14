package modelo;

public abstract class Pez extends Animal {

    private String tipoAgua;

    public Pez(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setTipoAgua(tipoAgua);
    }

    public String getTipoAgua() {
        return tipoAgua;
    }

    public void setTipoAgua(String v) {
        if (v == null || v.isBlank())throw new IllegalArgumentException("Atributo inválido");
        tipoAgua = v;
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pez";
    }
}
