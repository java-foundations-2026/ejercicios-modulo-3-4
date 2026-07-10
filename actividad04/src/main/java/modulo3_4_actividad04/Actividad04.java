package modulo3_4_actividad04;

public class Actividad04 {
    public static void main(String[] args) throws Exception {
        String a = "10";
        String b = "5";
        String resultado = a + b;
        
        int num1 = Integer.parseInt(a);
        int num2 = Integer.parseInt(b);
        int num3 = Integer.parseInt(resultado);
        num3 = num1 + num2;
        System.out.println("Resultado: " + num3);
    }
}
