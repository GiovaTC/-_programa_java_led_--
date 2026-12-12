# -_programa_java_led_-- :.

<img width="1254" height="1254" alt="image" src="https://github.com/user-attachments/assets/ff151d45-2521-4607-b9eb-9e152f765c22" />

```

programa de Java en IntelliJ IDEA, de tipo consola, que utilice dos condicionales if - else
para determinar e imprimir si un LED está ENCENDIDO o APAGADO.
1. Estructura del proyecto
ProgramaLed
│
└── src
    └── Main.java


2. Código completo – Main.java
El programa utiliza dos condicionales para evaluar el estado del LED.

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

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



3. Explicación de los dos condicionales
Primer condicional: verifica si el usuario ingresó el número 1.
if (opcion == 1) {
    led = true;
}


Segundo condicional: verifica el estado de la variable led.
if (led == true) {
    System.out.println("LED: ENCENDIDO");
} else {
    System.out.println("LED: APAGADO");
}


4. Ejecución del programa

```

<img width="764" height="467" alt="image" src="https://github.com/user-attachments/assets/860282ea-9559-456f-a05a-2e06cb51de50" />

```

5. Conceptos de Java utilizados
Concepto	Descripción
boolean	Variable lógica
true	LED encendido
false	LED apagado
if	Evalúa una condición
else	Ejecuta una alternativa
Scanner	Captura datos por teclado
System.out.println	Imprime resultados .
:. . / .  
