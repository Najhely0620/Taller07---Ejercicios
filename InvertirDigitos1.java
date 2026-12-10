import java.util.Scanner;

// Problema 7: Invertir digitos de un numero entero
// Ejemplo: 5392 -> 2935
public class InvertirDigitos1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numero;
        int invertido = 0;
        int digito;

        System.out.print("Ingrese un numero entero positivo: ");
        numero = teclado.nextInt();

        // Controlar que el numero sea positivo
        while (numero <= 0) {
            System.out.println("El numero debe ser positivo.");
            System.out.print("Ingrese un numero entero positivo: ");
            numero = teclado.nextInt();
        }

        // En cada vuelta se saca el ultimo digito y se agrega al invertido
        for (int n = numero; n > 0; n = n / 10) {
            digito = n % 10;
            invertido = invertido * 10 + digito;
        }

        System.out.println("El numero invertido es: " + invertido);

        teclado.close();
    }
}
