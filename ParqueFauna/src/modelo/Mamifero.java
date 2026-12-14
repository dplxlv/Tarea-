package modelo;

public abstract class Mamifero extends Animal {

    private String tipoPelaje;

    public Mamifero(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setTipoPelaje(tipoPelaje);
    }

    public String getTipoPelaje() {
        return tipoPelaje;
    }

    public void setTipoPelaje(String v) {
        if (v == null || v.isBlank())throw new IllegalArgumentException("Atributo inválido");
        tipoPelaje = v;
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamifero";
    }
}
