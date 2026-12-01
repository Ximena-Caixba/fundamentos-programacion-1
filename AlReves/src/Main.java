
public class Main {

    public static void mostrar(int[] numeros) {

        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        System.out.println();
    }

    public static void invertir(int[] numeros) {
        int aux;

        for (int i = 0; i < numeros.length / 2; i++) {
            aux = numeros[i];
            numeros[i] = numeros[numeros.length - 1 - i];
            numeros[numeros.length - 1 - i] = aux;
        }
    }

    public static int buscar(int[] numeros, int numero) {

        for (int i = 0; i < numeros.length; i++) {

            if (numeros[i] == numero) {
                return i + 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] numeros = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};

        System.out.println("Arreglo original:");
        mostrar(numeros);

        invertir(numeros);

        System.out.println("Arreglo invertido:");
        mostrar(numeros);

        System.out.println("Busqueda del 20: " + buscar(numeros, 20));

        System.out.println("Busqueda del 99: " + buscar(numeros, 99));
    }
}
