import modelo.*;
import servicios.*;
public class Pruebas {
    static void check(boolean b) {
        if (!b)throw new AssertionError();
    }
    static void rechazo(Runnable r) {
        try {
            r.run();
            throw new AssertionError();
        }
        catch (IllegalArgumentException e) {
        }
    }
    static void test(int n, Runnable r) {
        r.run();
        System.out.println("PASS " + n);
    }

    public static void main(String[] args) {
        ParqueFauna p = new ParqueFauna();
        Pato a = new Pato(1, "Pato", 2, 3, 100, "Lago", 0);
        Elefante e = new Elefante(2, "Elefante", 5, 500, 100, "Sabana", 0);
        Delfin d = new Delfin(3, "Delfín", 4, 80, 5, "Mar", 0);
        test(1, () -> {
            p.registrar(a); check(p.buscar(1) == a);
        }
        );
        test(2, () -> rechazo(() -> p.registrar(a.copia())));
        test(3, () -> rechazo(() -> a.setEdad( - 1)));
        test(4, () -> rechazo(() -> a.setPeso( - 1)));
        test(5, () -> rechazo(() -> p.buscar(99)));
        test(6, () -> {
            p.actividad(1, 1); check(a.getEnergia() == 85);
        }
        );
        p.registrar(e);
        p.registrar(d);
        test(7, () -> {
            p.actividad(2, 1); check(e.getEnergia() == 100);
        }
        );
        test(8, () -> {
            p.actividad(3, 2); check(d.getEnergia() == 5);
        }
        );
        test(9, () -> {
            a.setEnergia(90); a.alimentar(); check(a.getEnergia() == 100 && a.getCantidadAlimentos() == 1);
        }
        );
        test(10, () -> {
            a.setEnergia(80); a.descansar(30); check(a.getEnergia() == 100);
        }
        );
        test(11, () -> {
            Animal b = p.duplicar(1, 4); check(b != a && b instanceof Pato && b.getEnergia() == a.getEnergia());
        }
        );
        test(12, () -> {
            p.buscar(4).setNombre("Copia"); check(a.getNombre().equals("Pato"));
        }
        );
        test(13, () -> {
            Animal b = p.buscar(4); p.eliminar(4); check(!p.todos().contains(b)); for (int i = 1; i <= 6; i++)check(!p.capacidad(i).contains(b)); rechazo(() -> p.buscar(4));
        }
        );
        test(14, () -> {
            check(p.capacidad(1).contains(a) && p.capacidad(2).contains(a) && p.capacidad(3).contains(a) && p.capacidades(a) == 3);
        }
        );
        test(15, () -> new ParqueFauna().estadisticas());
    }
}
