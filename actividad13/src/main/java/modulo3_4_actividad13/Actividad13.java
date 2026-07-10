package modulo3_4_actividad13;

public class Actividad13 {
    public static void main(String[] args) {
        String nota1Texto = "7.5";
        String nota2Texto = "8.0";
        String nota3Texto = "9.0";

        // TODO: convierte y calcula el promedio.
        double nota1 = Double.parseDouble(nota1Texto);
        double nota2 = Double.parseDouble(nota2Texto);
        double nota3 = Double.parseDouble(nota3Texto);

        double promedio = (nota1 + nota2 + nota3) / 3;

        System.out.println("Promedio: " + promedio);
    }
}