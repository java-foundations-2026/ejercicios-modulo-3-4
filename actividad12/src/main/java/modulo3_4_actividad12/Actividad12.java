package modulo3_4_actividad12;

public class Actividad12 {
    public static void main(String[] args) {
        String precioTexto = "12.50";
        String cantidadTexto = "4";

        // TODO: convierte ambos valores y calcula el total.
        double precio = Double.parseDouble(precioTexto);
        int cantidad = Integer.parseInt(cantidadTexto);

        double total = precio * cantidad;

        System.out.println("Total: " + total);
    }
}