package resol.ApellidoM;
import java.util.Scanner;

public class Ejercicio10 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[10];
        double[] notas = new double[10];
        String[] resultados = new String[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Nombre alumno " + (i+1) + ": ");
            nombres[i] = sc.next();
            do {
                System.out.print("Nota (0-10): ");
                notas[i] = sc.nextDouble();
            } while (notas[i] < 0 || notas[i] > 10);
            
            resultados[i] = clasificar(notas[i]);
        }

        for (int i = 0; i < 10; i++) {
            System.out.println(nombres[i] + " - Nota: " + notas[i] + " (" + resultados[i] + ")");
        }
    }

    private static String clasificar(double nota) {
        if (nota < 5) return "Suspenso";
        if (nota < 7) return "Bien";
        if (nota < 9) return "Notable";
        return "Sobresaliente";
    }
}