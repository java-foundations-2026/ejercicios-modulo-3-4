package modulo3_4_actividad14;

public class Actividad14 {
    public static void main(String[] args) throws Exception {
        String metrosTexto = "2.5";
        double metros = Double.parseDouble(metrosTexto);
        double cent = metros * 100;
        double km = metros/1000;
        
        System.out.println("Metros:" + metros);
        System.out.println("Centimetros:" + cent);
        System.out.println("Kilometros:" + km);

        // TODO: convierte a double y calcula centimetros y kilometros.
    }
}
