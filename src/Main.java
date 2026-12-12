import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        // entrada por teclado !
        Scanner entrada = new Scanner(System.in);
        boolean led = false;

        System.out.println("================================");
        System.out.println("       SIMULADOR DE LED");
        System.out.println("================================");

        System.out.print("Ingrese 1 para prender el LED: ");
        int opcion = entrada.nextInt();

        // Primer condicional
        if (opcion == 1) {
            led = true;
        }

        // Segundo condicional
        if (led == true) {
            System.out.println("LED: ENCENDIDO");
        } else {
            System.out.println("LED: APAGADO");
        }

        System.out.println("================================");

        entrada.close();
    }
}   