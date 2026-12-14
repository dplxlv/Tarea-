package app;

import java.util.*;
import modelo.*;
import servicios.*;
import contratos.CreadorAnimal;
import java.util.HashMap;

public class Main {
    static final Scanner scanner = new Scanner(System.in);
    static final ParqueFauna parque = new ParqueFauna();

    private static final HashMap<Integer, CreadorAnimal> especies =
            new HashMap<>();

    static {
        especies.put(1, Pato::new);
        especies.put(2, Aguila::new);
        especies.put(3, Pinguino::new);
        especies.put(4, TortugaTerrestre::new);
        especies.put(5, Delfin::new);
        especies.put(6, Ganso::new);
        especies.put(7, Cisne::new);
        especies.put(8, Foca::new);
        especies.put(9, Elefante::new);
        especies.put(10, Murcielago::new);
        especies.put(11, Avestruz::new);
        especies.put(12, Tiburon::new);
        especies.put(13, Cocodrilo::new);
        especies.put(14, Hipopotamo::new);
        especies.put(15, Flamenco::new);
        especies.put(16, Perro::new);
        especies.put(17, Orca::new);
        especies.put(18, Pelicano::new);
        especies.put(19, Leon::new);
        especies.put(20, Gato::new);
        especies.put(21, Caballo::new);
        especies.put(22, Mono::new);
        especies.put(23, Jaguar::new);
        especies.put(24, Guepardo::new);
        especies.put(25, Koala::new);
        especies.put(26, Nutria::new);
        especies.put(27, Pulpo::new);
    }

    static String leer(String p) {
        System.out.print(p + ": ");
        return scanner.nextLine();
    }
    static int entero(String p) {
        return Integer.parseInt(leer(p));
    }
    static double decimal(String p) {
        return Double.parseDouble(leer(p));
    }
    private static Animal crearAnimal() {
        String[] nombres = {
            "Pato", "Aguila", "Pinguino", "TortugaTerrestre", "Delfin", "Ganso", "Cisne", "Foca", "Elefante", "Murcielago", "Avestruz", "Tiburon", "Cocodrilo", "Hipopotamo", "Flamenco", "Perro", "Orca", "Pelicano", "Leon", "Gato", "Caballo", "Mono", "Jaguar", "Guepardo", "Koala", "Nutria", "Pulpo"
        };
        for (int i = 0; i<nombres.length; i++)System.out.println((i + 1) + ". " + nombres[i]);
        int tipo = entero("Especie");
        if (tipo<1 || tipo>nombres.length)throw new IllegalArgumentException("Especie inválida");
        int id = entero("ID");
        String nombre = leer("Nombre");
        int edad = entero("Edad");
        double peso = decimal("Peso");
        int energia = entero("Energía");
        String habitat = leer("Hábitat");
        CreadorAnimal creador = especies.get(tipo);

        return creador.crear(id, nombre, edad, peso, energia, habitat, 0);
    }
    private static int menuCapacidades() {
        System.out.println("1 Volar/Voladores | 2 Nadar/Nadadores | 3 Caminar/Caminantes | 4 Trepar/Trepadores | 5 Correr/Corredores | 6 Bucear/Buceadores | 0 Regresar");
        return entero("Opción");
    }

    private static void mostrarMenu() {
        System.out.println("\n========== PARQUE DE FAUNA ==========");
        System.out.println("1. Registrar animal");
        System.out.println("2. Mostrar todos los animales");
        System.out.println("3. Buscar por ID");
        System.out.println("4. Buscar por nombre");
        System.out.println("5. Modificar animal");
        System.out.println("6. Eliminar animal");
        System.out.println("7. Escuchar sonidos");
        System.out.println("8. Clasificar por tipo");
        System.out.println("9. Clasificar por capacidad");
        System.out.println("10. Ejecutar actividad");
        System.out.println("11. Alimentar animal");
        System.out.println("12. Descansar");
        System.out.println("13. Duplicar animal");
        System.out.println("14. Mostrar varias capacidades");
        System.out.println("15. Estadísticas");
        System.out.println("0. Salir");
    }

    public static void main(String[] args) {
        while (true) {
            mostrarMenu();
            if (!scanner.hasNextLine())return;
            try {
                int opcion = entero("Opción");
                switch (opcion) {
                    case 0:return;
                    case 1:parque.registrar(crearAnimal());
                    System.out.println("Registro exitoso");
                    break;
                    case 2:parque.todos().forEach(Animal::mostrarInformacion);
                    break;
                    case 3:parque.buscar(entero("ID")).mostrarInformacion();
                    break;
                    case 4: {
                        String n = leer("Nombre");
                        boolean encontrado = false;
                        for (Animal a:parque.todos())if(a.getNombre().equalsIgnoreCase(n)) {
                            a.mostrarInformacion();
                            encontrado = true;
                        }
                        if (!encontrado)System.out.println("Animal inexistente");
                        break;
                    }
                    case 5: {
                        Animal a = parque.buscar(entero("ID"));
                        Animal b = a.copia();
                        b.setNombre(leer("Nombre"));
                        b.setEdad(entero("Edad"));
                        b.setPeso(decimal("Peso"));
                        b.setEnergia(entero("Energía"));
                        b.setHabitat(leer("Hábitat"));
                        a.setNombre(b.getNombre());
                        a.setEdad(b.getEdad());
                        a.setPeso(b.getPeso());
                        a.setEnergia(b.getEnergia());
                        a.setHabitat(b.getHabitat());
                        break;
                    }
                    case 6:parque.eliminar(entero("ID"));
                    break;
                    case 7:parque.todos().forEach(Animal::emitirSonido);
                    break;
                    case 8: {
                        Map<String, List<Animal>> tipos = new TreeMap<>();
                        for (Animal a:parque.todos())tipos.computeIfAbsent(a.obtenerTipoAnimal(), k -> new ArrayList<>()).add(a);
                        tipos.forEach((k, v) -> {
                            System.out.println(k); v.forEach(Animal::mostrarInformacion);
                        }
                        );
                        break;
                    }
                    case 9: {
                        int n = menuCapacidades();
                        if (n != 0)for(Object a:parque.capacidad(n))((Animal)a).mostrarInformacion();
                        break;
                    }
                    case 10: {
                        int n = menuCapacidades();
                        if (n != 0)parque.actividad(entero("ID"), n);
                        break;
                    }
                    case 11: {
                        Animal a = parque.buscar(entero("ID"));
                        int n = entero("Cantidad (0 estándar)");
                        if (n == 0)a.alimentar();
                        else a.alimentar(n);
                        break;
                    }
                    case 12: {
                        Animal a = parque.buscar(entero("ID"));
                        int n = entero("Minutos (0 estándar)");
                        if (n == 0)a.descansar();
                        else a.descansar(n);
                        break;
                    }
                    case 13:parque.duplicar(entero("ID original"), entero("Nuevo ID"));
                    break;
                    case 14:parque.todos().stream().filter(a -> parque.capacidades(a)>1).forEach(Animal::mostrarInformacion);
                    break;
                    case 15:parque.estadisticas();
                    break;
                    default:System.out.println("Opción inválida");
                }
            }
            catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
            catch (NoSuchElementException e) {
                return;
            }
        }
    }
}
