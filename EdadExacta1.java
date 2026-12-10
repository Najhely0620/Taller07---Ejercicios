import java.util.Scanner;

// Problema 3: Calculo de la edad en anios, meses y dias
// Se asume que todos los meses tienen 30 dias
public class EdadExacta1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int diaNac, mesNac, anioNac;
        int diaAct, mesAct, anioAct;
        int anios, meses, dias;

        System.out.println("Fecha nacimiento: ");
        System.out.print("Dia: ");
        diaNac = teclado.nextInt();
        System.out.print("Mes: ");
        mesNac = teclado.nextInt();
        System.out.print("Anio: ");
        anioNac = teclado.nextInt();

        System.out.println("Fecha actual: ");
        System.out.print("Dia: ");
        diaAct = teclado.nextInt();
        System.out.print("Mes: ");
        mesAct = teclado.nextInt();
        System.out.print("Anio: ");
        anioAct = teclado.nextInt();

        // Revisar si la fecha actual es menor que la fecha de nacimiento
        boolean fechaIncorrecta = false;
        if (anioAct < anioNac) {
            fechaIncorrecta = true;
        } else if (anioAct == anioNac && mesAct < mesNac) {
            fechaIncorrecta = true;
        } else if (anioAct == anioNac && mesAct == mesNac && diaAct < diaNac) {
            fechaIncorrecta = true;
        }

        if (fechaIncorrecta) {
            System.out.println("Datos de entrada incorrectos");
        } else {
            // Si los dias no alcanzan, se pide prestado un mes (30 dias)
            if (diaAct < diaNac) {
                diaAct = diaAct + 30;
                mesAct = mesAct - 1;
            }
            dias = diaAct - diaNac;

            // Si los meses no alcanzan, se pide prestado un anio (12 meses)
            if (mesAct < mesNac) {
                mesAct = mesAct + 12;
                anioAct = anioAct - 1;
            }
            meses = mesAct - mesNac;

            anios = anioAct - anioNac;

            System.out.println("Su edad exacta es " + anios + " años con " + meses + " meses y " + dias + " días");
        }

        teclado.close();
    }
}
