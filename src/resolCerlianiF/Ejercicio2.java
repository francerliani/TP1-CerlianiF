package resolCerlianiF;

import java.util.Scanner;

public class Ejercicio2 {

    public static void numeroPar(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese un número:");
        int num = sc.nextInt();

        if(num % 2 == 0)
            System.out.println("Es par");
        else
            System.out.println("No es par");
    }
}