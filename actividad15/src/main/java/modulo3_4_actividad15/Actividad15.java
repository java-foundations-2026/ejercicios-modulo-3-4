package modulo3_4_actividad15;

public class Actividad15 {
    public static void main(String[] args) throws Exception {
        String precioUnitarioTexto = "15.0";
        String cantidadTexto = "3";
        String impuestoTexto = "0.21";
        double subtotal;
        double impuestos;
        // TODO: convierte los datos y calcula la factura.
        double precioUnitarioNum = Double.parseDouble(precioUnitarioTexto);
        int cantidadNum = Integer.parseInt(cantidadTexto);
        double impuestoNum = Double.parseDouble(impuestoTexto);
        
        System.out.println("Subtotal: " + (subtotal = precioUnitarioNum * cantidadNum));
        System.out.println("Impuesto: " + (impuestos =subtotal * impuestoNum ));
        System.out.println("Total: " + (subtotal + impuestos));
    }
}
