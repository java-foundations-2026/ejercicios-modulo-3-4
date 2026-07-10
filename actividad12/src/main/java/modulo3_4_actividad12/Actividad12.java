package modulo3_4_actividad12;

public class Actividad12 {
    public static void main(String[] args) throws Exception {
        String precioTexto = "12.50";
        String cantidadTexto = "4";

        // TODO: convierte ambos valores y calcula el total.
        double resultado = Double.parseDouble(precioTexto);
        double cantidad = Double.parseDouble(cantidadTexto);

        double resultado2 = resultado * cantidad;
        System.out.println("El resultado es: " + resultado2);
    }
}
