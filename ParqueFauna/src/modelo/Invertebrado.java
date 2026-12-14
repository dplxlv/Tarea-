package modelo;

public abstract class Invertebrado extends Animal {

    private String tipoCuerpo;

    public Invertebrado(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoCuerpo) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setTipoCuerpo(tipoCuerpo);
    }

    public String getTipoCuerpo() {
        return tipoCuerpo;
    }

    public void setTipoCuerpo(String v) {
        if (v == null || v.isBlank())throw new IllegalArgumentException("Atributo inválido");
        tipoCuerpo = v;
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Invertebrado";
    }
}
