import java.util.Scanner;

// Problema 4: Menu con control de opciones
// Si la opcion no esta entre 1 y 3, se vuelve a mostrar el menu (do-while)
public class MenuOpciones3 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double num1, num2, resultado;
        int opcion;

        System.out.print("Ingrese el primer numero: ");
        num1 = teclado.nextDouble();
        System.out.print("Ingrese el segundo numero: ");
        num2 = teclado.nextDouble();

        do {
            System.out.println();
            System.out.println("OPERACIÓN A REALIZAR");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.print("Ingrese su opcion (1-3): ");
            opcion = teclado.nextInt();

            if (opcion < 1 || opcion > 3) {
                System.out.println("Opcion incorrecta, intente de nuevo.");
            }
        } while (opcion < 1 || opcion > 3);

        switch (opcion) {
            case 1:
                resultado = num1 + num2;
                System.out.println("La suma es: " + resultado);
                break;
            case 2:
                resultado = num1 - num2;
                System.out.println("La resta es: " + resultado);
                break;
            case 3:
                resultado = num1 * num2;
                System.out.println("La multiplicacion es: " + resultado);
                break;
        }

        teclado.close();
    }
}
