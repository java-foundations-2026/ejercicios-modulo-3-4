package modulo3_4_actividad11;

public class Actividad11 {
    public static void main(String[] args) throws Exception {
        String anioNacimientoTexto = "2008";
        int anioActual = 2026;

        // TODO: calcula la edad aproximada.
        double anioNacimiento = Integer.parseInt(anioNacimientoTexto);

        int edadProxima = anioActual - 2008;
        System.out.println("La edad aproximada es: " + edadProxima + " años");

    }
}
