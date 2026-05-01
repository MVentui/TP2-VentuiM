package resol.ApellidoM;
import java.time.LocalDate;

public class Ejercicio2 {
    public static void ejecutar() {
        LocalDate fechaNac = LocalDate.of(2000, 10, 15); // Cambiala por la tuya
        LocalDate hoy = LocalDate.now();
        long dias = hoy.toEpochDay() - fechaNac.toEpochDay();
        System.out.println("Han pasado " + dias + " días desde tu nacimiento.");
    }
}