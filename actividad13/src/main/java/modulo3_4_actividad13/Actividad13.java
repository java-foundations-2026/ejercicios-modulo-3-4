package modulo3_4_actividad13;

public class Actividad13 {
    public static void main(String[] args) throws Exception {
        String nota1Texto = "7.5";
        String nota2Texto = "8.0";
        String nota3Texto = "9.0";
        double a = Double.parseDouble(nota1Texto);
        double b = Double.parseDouble(nota2Texto);
        double c = Double.parseDouble(nota3Texto);
        double promedio = (a+b+c)/3;
        
        System.out.println("Promedio: " +promedio);
        // TODO: convierte y calcula el promedio.
    }
}
