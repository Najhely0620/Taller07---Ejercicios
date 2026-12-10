import java.util.Scanner;

// Problema 5: Estadisticas numeros 4
// Pide una cantidad de numeros (pueden ser negativos) y muestra:
// media aritmetica, mayor, menor, cantidad de positivos y de negativos
public class EstadNumeros4 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int cantidad;
        double numero;
        double suma = 0;
        double media;
        double mayor = 0;
        double menor = 0;
        int positivos = 0;
        int negativos = 0;

        System.out.print("Cuantos numeros va a ingresar: ");
        cantidad = teclado.nextInt();

        if (cantidad <= 0) {
            System.out.println("Debe ingresar al menos un numero.");
        } else {
            for (int i = 1; i <= cantidad; i++) {
                System.out.print("Ingrese el numero " + i + ": ");
                numero = teclado.nextDouble();

                suma = suma + numero;

                // El primer numero es el mayor y el menor al inicio
                if (i == 1) {
                    mayor = numero;
                    menor = numero;
                } else {
                    if (numero > mayor) {
                        mayor = numero;
                    }
                    if (numero < menor) {
                        menor = numero;
                    }
                }

                if (numero > 0) {
                    positivos++;
                } else if (numero < 0) {
                    negativos++;
                }
            }

            media = suma / cantidad;

            System.out.println("Media aritmetica: " + media);
            System.out.println("Numero mayor: " + mayor);
            System.out.println("Numero menor: " + menor);
            System.out.println("Cantidad de positivos: " + positivos);
            System.out.println("Cantidad de negativos: " + negativos);
        }

        teclado.close();
    }
}
