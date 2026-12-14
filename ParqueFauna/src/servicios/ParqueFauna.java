package servicios;

import java.util.*;
import modelo.*;
import contratos.*;

public class ParqueFauna {

    private final ArrayList<Animal> animales = new ArrayList<>();

    private final HashMap<Integer, Animal> animalesPorId = new HashMap<>();

    private final ArrayList<Volador> voladores = new ArrayList<>();

    private final ArrayList<Nadador> nadadores = new ArrayList<>();

    private final ArrayList<Caminante> caminantes = new ArrayList<>();

    private final ArrayList<Trepador> trepadores = new ArrayList<>();

    private final ArrayList<Corredor> corredores = new ArrayList<>();

    private final ArrayList<Buceador> buceadores = new ArrayList<>();

    public void registrar(Animal a) {
        if (animalesPorId.containsKey(a.getId()))throw new IllegalArgumentException("ID existente");
        animales.add(a);
        animalesPorId.put(a.getId(), a);
        if (a instanceof Volador) voladores.add((Volador)a);
        if (a instanceof Nadador) nadadores.add((Nadador)a);
        if (a instanceof Caminante) caminantes.add((Caminante)a);
        if (a instanceof Trepador) trepadores.add((Trepador)a);
        if (a instanceof Corredor) corredores.add((Corredor)a);
        if (a instanceof Buceador) buceadores.add((Buceador)a);
    }

    public Animal buscar(int id) {
        Animal a = animalesPorId.get(id);
        if (a == null)throw new IllegalArgumentException("Animal inexistente");
        return a;
    }

    public List<Animal> todos() {
        return new ArrayList<>(animales);
    }

    public void eliminar(int id) {
        Animal a = buscar(id);
        animales.remove(a);
        animalesPorId.remove(id);
        voladores.remove(a);
        nadadores.remove(a);
        caminantes.remove(a);
        trepadores.remove(a);
        corredores.remove(a);
        buceadores.remove(a);
    }

    public Animal duplicar(int id, int nuevo) {
        Animal a = buscar(id).copia();
        a.setId(nuevo);
        registrar(a);
        return a;
    }

    public List< ? > capacidad(int n) {
        switch (n) {
            case 1: return new ArrayList<>(voladores);
            case 2: return new ArrayList<>(nadadores);
            case 3: return new ArrayList<>(caminantes);
            case 4: return new ArrayList<>(trepadores);
            case 5: return new ArrayList<>(corredores);
            case 6: return new ArrayList<>(buceadores);
            default:throw new IllegalArgumentException("Opción inválida");
        }
    }

    public void actividad(int id, int n) {
        Animal a = buscar(id);
        switch (n) {
            case 1: if (a instanceof Volador) ((Volador)a).volar();
            else System.out.println("Capacidad no soportada");
            break;
            case 2: if (a instanceof Nadador) ((Nadador)a).nadar();
            else System.out.println("Capacidad no soportada");
            break;
            case 3: if (a instanceof Caminante) ((Caminante)a).caminar();
            else System.out.println("Capacidad no soportada");
            break;
            case 4: if (a instanceof Trepador) ((Trepador)a).trepar();
            else System.out.println("Capacidad no soportada");
            break;
            case 5: if (a instanceof Corredor) ((Corredor)a).correr();
            else System.out.println("Capacidad no soportada");
            break;
            case 6: if (a instanceof Buceador) ((Buceador)a).bucear();
            else System.out.println("Capacidad no soportada");
            break;
            default:throw new IllegalArgumentException("Opción inválida");
        }
    }

    public int capacidades(Animal a) {
        return (a instanceof Volador ? 1:0) + (a instanceof Nadador ? 1:0) + (a instanceof Caminante ? 1:0) + (a instanceof Trepador ? 1:0) + (a instanceof Corredor ? 1:0) + (a instanceof Buceador ? 1:0);
    }

    public void estadisticas() {
        System.out.println("Total: " + animales.size());
        Map<String, Integer> tipos = new TreeMap<>();
        int[] grupos = new int[3];
        double edad = 0, peso = 0, energia = 0;
        long comidas = 0;
        Animal mayorEdad = null, mayorPeso = null;
        for (Animal a:animales) {
            tipos.merge(a.obtenerTipoAnimal(), 1, Integer::sum);
            int c = capacidades(a);
            if (c>0)grupos[Math.min(c, 3) - 1]++;
            edad += a.getEdad();
            peso += a.getPeso();
            energia += a.getEnergia();
            comidas += a.getCantidadAlimentos();
            if (mayorEdad == null || a.getEdad()>mayorEdad.getEdad())mayorEdad = a;
            if (mayorPeso == null || a.getPeso()>mayorPeso.getPeso())mayorPeso = a;
        }
        System.out.println("Tipos: " + tipos);
        for (int i = 1; i <= 6; i++)System.out.println("Capacidad " + i + ": " + capacidad(i).size());
        System.out.println("Una, dos, tres o más: " + Arrays.toString(grupos));
        int n = animales.size();
        System.out.printf("Promedios edad/peso/energía: %.2f / %.2f / %.2f%n", n == 0 ? 0:edad/n, n == 0 ? 0:peso/n, n == 0 ? 0:energia/n);
        System.out.println("Mayor edad: " + (mayorEdad == null ? "Ninguno":mayorEdad.getNombre()));
        System.out.println("Mayor peso: " + (mayorPeso == null ? "Ninguno":mayorPeso.getNombre()));
        System.out.println("Energía inferior a 20:");
        animales.stream().filter(a -> a.getEnergia()<20).forEach(Animal::mostrarInformacion);
        System.out.println("Alimentaciones: " + comidas);
    }
}
