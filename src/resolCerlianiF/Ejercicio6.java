package resolCerlianiF;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio6 {

    public static void adivinar() {

        Random r = new Random();
        Scanner sc = new Scanner(System.in);

        int secreto = r.nextInt(100) + 1;
        int intento;

        do {

            System.out.println("Ingrese número:");
            intento = sc.nextInt();

            if(intento > secreto)
                System.out.println("Más bajo");

            else if(intento < secreto)
                System.out.println("Más alto");

        } while(intento != secreto);

        System.out.println("¡Correcto!");
    }
}
