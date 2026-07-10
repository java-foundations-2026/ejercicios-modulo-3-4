package modulo3_4_actividad07;

public class Actividad07 {
    public static void main(String[] args) throws Exception {
        String precioTexto = "7.5";

        // TODO: convierte a double y calcula dos unidades.
        double precioUnitario = Double.parseDouble(precioTexto);
        
        double precioPorUnidad = precioUnitario * 2;
        
        System.out.println("Precio unitario: " + precioUnitario);
        System.out.println("Precio dos unidades: " + precioPorUnidad);
    }
}
