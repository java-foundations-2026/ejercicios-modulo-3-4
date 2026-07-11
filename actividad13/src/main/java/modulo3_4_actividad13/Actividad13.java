package modulo3_4_actividad13;

public class Actividad13 {
    public static void main(String[] args) throws Exception {
        String nota1Texto = "7.5";
        String nota2Texto = "8.0";
        String nota3Texto = "9.0";

        // TODO: convierte y calcula el promedio.
        
        double nota1Num = Double.parseDouble(nota1Texto);
        double nota2Num = Double.parseDouble(nota2Texto);
        double nota3Num = Double.parseDouble(nota3Texto);
        System.out.println("Promedio: " + ((nota1Num + nota2Num+ nota3Num) / 3));
    }
}
