package modulo3_4_actividad14;

public class Actividad14 {
    public static void main(String[] args) throws Exception {
        String metrosTexto = "2.5";

        // TODO: convierte a double y calcula centimetros y kilometros.
        double metroNum = Double.parseDouble(metrosTexto);
        System.out.println("Metros: " + metroNum);
        System.out.println("Centimetros: " + metroNum * 100);
        System.out.println("Kilometros: " + metroNum / 1000);

    }
}
