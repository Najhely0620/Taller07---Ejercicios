import java.util.Scanner;

// Problema 1: Sucesion Fibonacci
// Muestra los N primeros elementos de la sucesion de Fibonacci
public class Fibonacci1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        byte n;
        int fib_anterior;
        int fib_nuevo;
        int proximo;
        byte c;

        System.out.print("Ingrese los elementos fibonacci a mostrar: ");
        n = teclado.nextByte();

        fib_anterior = 0;
        System.out.println(fib_anterior);
        fib_nuevo = 1;

        for (c = 2; c <= n; c++) {
            System.out.println(fib_nuevo);
            proximo = fib_anterior + fib_nuevo;
            fib_anterior = fib_nuevo;
            fib_nuevo = proximo;
        }

        teclado.close();
    }
}
