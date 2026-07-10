package modulo3_4_actividad15;

public class Actividad15 {
    public static void main(String[] args) throws Exception {
        String precioUnitarioTexto = "15.0";
        String cantidadTexto = "3";
        String impuestoTexto = "0.21";

        // TODO: convierte los datos y calcula la factura.

        double precioUnitario = Double.parseDouble(precioUnitarioTexto);
        int cantidad = Integer.parseInt(cantidadTexto);
        double impuesto = Double.parseDouble(impuestoTexto);

        double subtotal = precioUnitario * cantidad;
        double impuestoTotal = subtotal * impuesto;
        double totalFinal = subtotal + impuestoTotal;

        System.out.println("Subtotal: " + subtotal);
        System.out.println("Impuesto: " + impuestoTotal);
        System.out.println("Total: " + totalFinal);
    }
}
