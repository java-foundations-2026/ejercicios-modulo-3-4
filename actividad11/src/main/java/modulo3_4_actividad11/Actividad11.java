package modulo3_4_actividad11;

public class Actividad11 {
    public static void main(String[] args) throws Exception {
        String anioNacimientoTexto = "2008";
        int anioActual = 2026;

        // TODO: calcula la edad aproximada.
        int anioNacimientoInt = Integer.parseInt(anioNacimientoTexto);
        int edadActual = anioActual - anioNacimientoInt;
        
        System.out.println("Edad aproximada: " + edadActual);
    }
}
