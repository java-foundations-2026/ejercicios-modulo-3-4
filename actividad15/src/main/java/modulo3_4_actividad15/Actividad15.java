package modulo3_4_actividad15;

public class Actividad15 {
    public static void main(String[] args) throws Exception {
        String precioUnitarioTexto = "15.0";
        String cantidadTexto = "3";
        String impuestoTexto = "0.21";
        double sub = Double.parseDouble(precioUnitarioTexto)*Double.parseDouble(cantidadTexto);
        double imp = Double.parseDouble(impuestoTexto)*sub;
        double tf = sub + imp;
        
        System.out.println("Subtotal:" + sub);
        System.out.println("Impuesto:" + imp);
       System.out.println("Total final:" + tf);

        // TODO: convierte los datos y calcula la factura.
    }
}
