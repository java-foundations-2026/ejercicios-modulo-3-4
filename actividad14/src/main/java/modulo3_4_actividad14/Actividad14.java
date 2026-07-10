package modulo3_4_actividad14;

public class Actividad14 {
    public static void main(String[] args) throws Exception {
        String metrosTexto = "2.5";

        // TODO: convierte a double y calcula centimetros y kilometros.
   
        double metros = Double.parseDouble(metrosTexto);
        double centimetros = metros * 100;
        double kilometros = metros / 1000;

        System.out.println("Metros: " + metros);
        System.out.println("Centimetros: " + centimetros);
        System.out.println("Kilometros: " + kilometros);
        
    }
}
