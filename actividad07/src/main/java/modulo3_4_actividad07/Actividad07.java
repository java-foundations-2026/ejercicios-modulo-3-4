package modulo3_4_actividad07;

public class Actividad07 {
    public static void main(String[] args) throws Exception {
        String precioTexto = "7.5";

        // TODO: convierte a double y calcula dos unidades.
        double precioUnidad = Double.parseDouble(precioTexto);
        int unidades = 2;
        double totalDosUnidades = precioUnidad * unidades;
        System.out.println("Precio unitario: " + precioUnidad);
        System.out.println("Precio dos unidades: "+ totalDosUnidades);
        
        
    }
}
