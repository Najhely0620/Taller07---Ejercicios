import java.util.Scanner;

// Problema 6: Mostrar caracteres de una palabra
// Muestra cada caracter de la palabra en una linea distinta
public class MostrarCaracteres1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String palabra;

        System.out.print("Ingrese una palabra: ");
        palabra = teclado.nextLine();

        // Controlar que no se ingrese una cadena vacia
        while (palabra.length() == 0) {
            System.out.println("No ingreso nada. Intente de nuevo.");
            System.out.print("Ingrese una palabra: ");
            palabra = teclado.nextLine();
        }

        for (int i = 0; i < palabra.length(); i++) {
            System.out.println(palabra.charAt(i));
        }

        teclado.close();
    }
}
