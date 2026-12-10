import java.util.Scanner;

// Problema 2: Listar numeros primos
// Lista los N primeros numeros primos
public class ListaNumPrimos1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        byte ele_mostrar;
        byte encontrados;
        int num;
        String esPrimo;
        int c;

        System.out.print("Ingrese la cantidad de primos a mostrar: ");
        ele_mostrar = teclado.nextByte();

        encontrados = 0;
        num = 2;

        while (encontrados < ele_mostrar) {
            esPrimo = "S";
            c = num - 1;

            while (c >= 2) {
                if (num % c == 0) {
                    esPrimo = "N";
                }
                c = c - 1;
            }

            if (esPrimo.equals("S")) {
                System.out.println(num);
                encontrados++;
            }

            num = num + 1;
        }

        teclado.close();
    }
}
