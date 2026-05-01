package resol.ApellidoM;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Ejercicio6 {
    public static void ejecutar() {
        LocalDate cumple = LocalDate.of(2000, 10, 15); // Fecha de ejemplo
        LocalDate hoy = LocalDate.now();
        LocalDate proximoCumple = cumple.withYear(hoy.getYear());

        if (proximoCumple.isBefore(hoy) || proximoCumple.isEqual(hoy)) {
            proximoCumple = proximoCumple.plusYears(1);
        }

        long diasFaltan = hoy.until(proximoCumple, ChronoUnit.DAYS);
        System.out.println("Faltan " + diasFaltan + " días para tu cumple.");
    }
}