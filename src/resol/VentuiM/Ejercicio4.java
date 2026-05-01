package resol.ApellidoM;
import java.time.LocalDate;

public class Ejercicio4 {
    public static void ejecutar() {
        LocalDate fechaNac = LocalDate.of(2000, 5, 1); // Ejemplo
        System.out.println("Naciste un día: " + fechaNac.getDayOfWeek());
    }
}