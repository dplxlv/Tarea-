package modelo;

public abstract class Animal {

    private int id, edad, energia, cantidadAlimentos;

    private String nombre, habitat;

    private double peso;

    public Animal(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        setId(id);
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
        setEnergia(energia);
        setHabitat(habitat);
        setCantidadAlimentos(cantidadAlimentos);
    }

    public int getId() {
        return id;
    }

    public void setId(int v) {
        if (v <= 0)throw new IllegalArgumentException("ID inválido");
        id = v;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String v) {
        if (v == null || v.isBlank())throw new IllegalArgumentException("Nombre vacío");
        nombre = v;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int v) {
        if (v<0)throw new IllegalArgumentException("Edad inválida");
        edad = v;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double v) {
        if (!Double.isFinite(v) || v <= 0)throw new IllegalArgumentException("Peso inválido");
        peso = v;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int v) {
        if (v<0 || v>100)throw new IllegalArgumentException("Energía inválida");
        energia = v;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String v) {
        if (v == null || v.isBlank())throw new IllegalArgumentException("Hábitat vacío");
        habitat = v;
    }

    public int getCantidadAlimentos() {
        return cantidadAlimentos;
    }

    public void setCantidadAlimentos(int v) {
        if (v<0)throw new IllegalArgumentException("Contador inválido");
        cantidadAlimentos = v;
    }

    public abstract void emitirSonido();

    public abstract String obtenerTipoAnimal();

    public abstract Animal copia();

    public void mostrarInformacion() {
        System.out.printf("%d | %s | %s | edad %d | peso %.2f | energía %d | %s | comidas %d%n", id, nombre, getClass().getSimpleName(), edad, peso, energia, habitat, cantidadAlimentos);
    }

    private void recuperar(long n) {
        energia = (int)Math.min(100, energia + n);
    }

    public void descansar() {
        recuperar(10);
    }

    public void descansar(int minutos) {
        if (minutos <= 0)throw new IllegalArgumentException("Minutos inválidos");
        recuperar(minutos);
    }

    public void alimentar() {
        recuperar(20);
        cantidadAlimentos++;
    }

    public void alimentar(int cantidad) {
        if (cantidad <= 0)throw new IllegalArgumentException("Cantidad inválida");
        recuperar(5L*cantidad);
        cantidadAlimentos++;
    }

    protected void actividad(String nombre, int costo) {
        if (energia<costo) {
            System.out.println("Energía insuficiente");
            return;
        }
        energia -= costo;
        System.out.println(nombre + ": energía " + energia);
    }
}
