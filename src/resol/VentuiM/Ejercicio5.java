package resol.ApellidoM;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio5 {
    public static void ejecutar() {
        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime parcial = LocalDateTime.of(2026, 6, 25, 19, 20);
        Duration d = Duration.between(ahora, parcial);
        
        System.out.println("Resta para el parcial: " + d.toDays() + " días y " + (d.toHours() % 24) + " horas.");
        // Aquí podrías agregar un cálculo estimado de clases restantes según tu cronograma
    }
}