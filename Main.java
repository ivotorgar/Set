import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {

    private static Map<String, CuerpoCeleste> sistemaSolar = new HashMap<>();
    private static Set<CuerpoCeleste> planetas = new HashSet<>();

    public static void main(String[] args) {

        agregarPlaneta(new Planeta("Mercurio", 88));
        agregarPlaneta(new Planeta("Venus", 225));
        agregarPlaneta(new Planeta("Tierra", 365));
        agregarPlaneta(new Planeta("Marte", 687));
        agregarPlaneta(new Planeta("Jupiter", 4332));
        agregarPlaneta(new Planeta("Saturno", 10759));
        agregarPlaneta(new Planeta("Urano", 30660));
        agregarPlaneta(new Planeta("Neptuno", 165));
        agregarPlaneta(new Planeta("Pluton", 248));


        System.out.println("Planetas:");
        for (CuerpoCeleste planeta : planetas) {
            System.out.println(planeta.getNombre());
        }


        System.out.println("\nLunas de Marte:");
        for (CuerpoCeleste satelite : sistemaSolar.get("Marte").getSatelites()) {
            System.out.println(satelite.getNombre());
        }


        Set<CuerpoCeleste> lunas = new HashSet<>();
        for (CuerpoCeleste planeta : planetas) {
            lunas.addAll(planeta.getSatelites());
        }


        System.out.println("\nTodas las lunas:");
        for (CuerpoCeleste l : lunas) {
            System.out.println(l.getNombre());
        }


        CuerpoCeleste pluton2 = new Planeta("Pluton", 884);
        planetas.add(pluton2);

        System.out.println("\nPlanetas tras añadir Plutón-884:");
        for (CuerpoCeleste planeta : planetas) {
            System.out.println(planeta);
        }


        CuerpoCeleste plutonEnano = new PlanetaEnano("Pluton", 884);
        planetas.add(plutonEnano);

        System.out.println("\nPlanetas tras añadir Plutón como planeta enano:");
        for (CuerpoCeleste planeta : planetas) {
            System.out.println(planeta);
        }


        Set<CuerpoCeleste> planetasCopia = new HashSet<>(planetas);

        Set<CuerpoCeleste> interseccion = new HashSet<>(planetas);
        interseccion.retainAll(planetasCopia);

        Set<CuerpoCeleste> diferencia = new HashSet<>(planetas);
        diferencia.removeAll(planetasCopia);

        System.out.println("\nIntersección: " + interseccion.size());
        System.out.println("Diferencia: " + diferencia.size());
    }

    private static void agregarPlaneta(Planeta planeta) {
        sistemaSolar.put(planeta.getNombre(), planeta);
        planetas.add(planeta);
    }
}