package modulo3_4_actividad07;

public class Actividad07 {
    public static void main(String[] args) {
        String precioTexto = "7.5";
        
        // TODO: convierte a double y calcula dos unidades.
        double precio = Double.parseDouble(precioTexto);
        double precioDosUnidades = precio * 2;

        System.out.println("Precio unitario: " + precio);
        System.out.println("Precio dos unidades: " + precioDosUnidades);
    }
}