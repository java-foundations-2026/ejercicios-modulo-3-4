package modulo3_4_actividad13;

public class Actividad13 {
    public static void main(String[] args) throws Exception {
        String nota1Texto = "7.5";
        String nota2Texto = "8.0";
        String nota3Texto = "9.0";

        // TODO: convierte y calcula el promedio.

        double resultado = Double.parseDouble(nota1Texto);
        double resultado2 = Double.parseDouble(nota2Texto);
        double resultado3 = Double.parseDouble(nota3Texto);

        double promedio = (resultado + resultado2 + resultado3) / 3;
        System.out.println("El promedio es: " + promedio);
    }
}
