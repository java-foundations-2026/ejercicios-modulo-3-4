package modulo3_4_actividad15;

public class Actividad15 {
    public static void main(String[] args) throws Exception {
        String precioUnitarioTexto = "15.0";
        String cantidadTexto = "3";
        String impuestoTexto = "0.21";

        // TODO: convierte los datos y calcula la factura.
        
        double precioUnitarioDouble = Double.parseDouble(precioUnitarioTexto);
        double cantidadDouble = Double.parseDouble(cantidadTexto);
        double impuestoDouble = Double.parseDouble(impuestoTexto);
        
        double total = (precioUnitarioDouble * cantidadDouble) + (precioUnitarioDouble * cantidadDouble * impuestoDouble); 
        
        System.out.println("Subtotal: " + (precioUnitarioDouble * cantidadDouble));
        System.out.println("Impuesto: " + (precioUnitarioDouble * cantidadDouble * impuestoDouble));
        System.out.println("Total final: " + total);
        
        
    }
}
