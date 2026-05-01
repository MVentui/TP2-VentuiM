package resol.ApellidoM;
import java.util.Scanner;

import resol.VentuiM.Ejercicio1;
import resol.VentuiM.Ejercicio10;
import resol.VentuiM.Ejercicio2;
import resol.VentuiM.Ejercicio3;
import resol.VentuiM.Ejercicio4;
import resol.VentuiM.Ejercicio5;
import resol.VentuiM.Ejercicio6;
import resol.VentuiM.Ejercicio7;
import resol.VentuiM.Ejercicio8;
import resol.VentuiM.Ejercicio9;

public class Principal {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        int opcion;

        System.out.println("--- TP2 - Makú ---");
        System.out.println("Seleccione un ejercicio (1-10):");
        opcion = sn.nextInt();

        switch (opcion) {
    case 1: Ejercicio1.ejecutar(); break;
    case 2: Ejercicio2.ejecutar(); break;
    case 3: Ejercicio3.ejecutar(); break;
    case 4: Ejercicio4.ejecutar(); break;
    case 5: Ejercicio5.ejecutar(); break;
    case 6: Ejercicio6.ejecutar(); break;
    case 7: Ejercicio7.ejecutar(); break;
    case 8: Ejercicio8.ejecutar(); break;
    case 9: Ejercicio9.ejecutar(); break;
    case 10: Ejercicio10.ejecutar(); break;
        }
    }
}