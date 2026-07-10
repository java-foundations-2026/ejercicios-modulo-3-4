package modulo3_4_actividad12;

public class Actividad12 {
    public static void main(String[] args) throws Exception {
        String precioTexto = "12.50";
        String cantidadTexto = "4";

        // TODO: convierte ambos valores y calcula el total.
        double precioInt = Double.parseDouble(precioTexto);
        int cantidadInt = Integer.parseInt(cantidadTexto);
        
        double total = precioInt * cantidadInt;
        
        System.out.println("Total: " + total);
    }
}
