package modulo3_4_actividad06;

public class Actividad06 {
    public static void main(String[] args) {
        String edadTexto = "15";
        
        // TODO: convierte a int y calcula la edad del proximo anio.
        int edad = Integer.parseInt(edadTexto);
        int edadProximoAnio = edad + 1;

        System.out.println("Edad actual: " + edad);
        System.out.println("Edad proximo anio: " + edadProximoAnio);
    }
}