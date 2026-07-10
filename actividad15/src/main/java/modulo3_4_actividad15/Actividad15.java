package modulo3_4_actividad15;

public class Actividad15 {
    public static void main(String[] args) throws Exception {
        String precioUnitarioTexto = "15.0";
        String cantidadTexto = "3";
        String impuestoTexto = "0.21";
        double a = Double.parseDouble(precioUnitarioTexto);
        double b = Double.parseDouble(cantidadTexto);
        double c = Double.parseDouble(impuestoTexto);
        
        double subtotal = a * b;
        double impuesto = subtotal * c;
        double total = subtotal + impuesto;
        
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Impuesto: " + impuesto);
        System.out.println("Total final: " +total);
        // TODO: convierte los datos y calcula la factura.
    }
}
