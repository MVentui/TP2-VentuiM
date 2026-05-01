package resol.ApellidoM;
import java.util.Scanner;

public class Ejercicio8 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Litros en el depósito: ");
        double litros = sc.nextDouble();
        System.out.println("Km en carretera normal: " + calcularNormal(litros));
        System.out.println("Km en carretera desigual: " + calcularDesigual(litros));
    }

    public static double calcularNormal(double l) { return (l * 100) / 8; }
    public static double calcularDesigual(double l) { return (l * 100) / (8 * 1.15); }
}