package modulo3_4_actividad07;

public class Actividad07 {
    public static void main(String[] args) throws Exception {
        String precioTexto = "7.5";
        String precioDoble = "2";
        double resultado = Double.parseDouble(precioTexto)*Double.parseDouble(precioDoble);
        System.out.println("Precio unitario: " + precioTexto);
        System.out.println("Precio dos unidades: " + resultado);
        // TODO: convierte a double y calcula dos unidades.
    }
}
