package resol.ApellidoM;
import java.util.Scanner;

public class Ejercicio9 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Monto a retirar: ");
        int monto = sc.nextInt();
        int[] billetes = {20000, 10000, 1000, 500, 200, 100, 50, 20, 10};

        for (int b : billetes) {
            int cantidad = monto / b;
            if (cantidad > 0) {
                System.out.println(cantidad + " billetes de $" + b);
                monto %= b;
            }
        }
    }
}