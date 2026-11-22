
import java.util.Scanner;

public class Main {

    static Scanner teclado = new Scanner(System.in);

    public static int[] capturarCalificaciones() {

        int[] calificaciones = new int[10];
        int i = 0;

        while (i < 10) {
            System.out.println("Ingresa calificacion del alumno " + (i + 1) + ":");
            int nota = teclado.nextInt();

            if (nota >= 0 && nota <= 100) {
                calificaciones[i] = nota;
                i++;
            } else {
                System.out.println("Calificacion invalida. Ingresa otra:");
            }
        }

        return calificaciones;
    }

    public static void mostrarCalificaciones(int[] calificaciones) {

        System.out.println("\nCalificaciones capturadas:");

        int i = 0;

        while (i < 10) {
            System.out.println("Alumno " + (i + 1) + ": " + calificaciones[i]);
            i++;
        }
    }

    public static int contarAprobados(int[] calificaciones) {

        int aprobados = 0;
        int i = 0;

        while (i < calificaciones.length) {
            if (calificaciones[i] >= 70) {
                aprobados++;
            }
            i++;
        }

        return aprobados;
    }

    public static int contarReprobados(int[] calificaciones) {

        int reprobados = 0;
        int i = 0;

        while (i < calificaciones.length) {
            if (calificaciones[i] < 70) {
                reprobados++;
            }
            i++;
        }

        return reprobados;
    }

    public static void main(String[] args) {

        int[] calificaciones = capturarCalificaciones();

        mostrarCalificaciones(calificaciones);
        int aprobados = contarAprobados(calificaciones);
        int reprobados = contarReprobados(calificaciones);

        System.out.println("Alumnos aprobados: " + aprobados);
        System.out.println("Alumnos reprobados: " + reprobados);
    }
}
