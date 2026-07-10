package modulo3_4_actividad07;

public class Actividad07 {
    public static void main(String[] args) throws Exception {
        String precioTexto = "7.5";
        double precio = Double.parseDouble(precioTexto);
        precio = (precio * 2);
        
        System.out.println("PrecioUnitario: " +precioTexto+ " \nPrecio dos unidades: " +precio);

        // TODO: convierte a double y calcula dos unidades.
    }
}
