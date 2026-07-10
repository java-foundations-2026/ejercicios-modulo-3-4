package modulo3_4_actividad12;

public class Actividad12 {
    public static void main(String[] args) throws Exception {
        String precioTexto = "12.50";
        String cantidadTexto = "4";
        double a = Double.parseDouble(precioTexto);
        int b = Integer.parseInt(cantidadTexto);
        double total = a * b;
        System.out.println("Total: " +total);
        // TODO: convierte ambos valores y calcula el total.
    }
}
