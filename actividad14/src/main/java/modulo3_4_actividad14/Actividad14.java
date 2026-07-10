package modulo3_4_actividad14;

public class Actividad14 {
    public static void main(String[] args) throws Exception {
        String metrosTexto = "2.5";
        double a = Double.parseDouble(metrosTexto);
        double cent = a * 100;
        double kilo = a / 1000;
        System.out.println("Metros: " + metrosTexto);
        System.out.println("Centimetros: " + cent);
        System.out.println("Kilometros: " + kilo);
        // TODO: convierte a double y calcula centimetros y kilometros.
    }
}
