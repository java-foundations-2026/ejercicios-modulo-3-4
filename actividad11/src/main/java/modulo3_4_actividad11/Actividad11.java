package modulo3_4_actividad11;

public class Actividad11 {
    public static void main(String[] args) {
        String anioNacimientoTexto = "2008";
        int anioActual = 2026;

        // TODO: calcula la edad aproximada.
        int anioNacimiento = Integer.parseInt(anioNacimientoTexto);
        int edad = anioActual - anioNacimiento;

        System.out.println("Edad aproximada: " + edad);
    }
}