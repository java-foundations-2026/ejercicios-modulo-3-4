package modulo3_4_actividad14;

public class Actividad14 {
    public static void main(String[] args) throws Exception {
        String metrosTexto = "2.5";

        // TODO: convierte a double y calcula centimetros y kilometros.
        double metrosDouble = Double.parseDouble(metrosTexto);
        
        double centimetros = metrosDouble * 100;
        
        double kilometros = metrosDouble / 1000;
        
        
        System.out.println("Metros: " + metrosDouble);
        System.out.println("Centimetros: " + centimetros);
        System.out.println("Kilometros: " + kilometros);
        
        
    }
}
