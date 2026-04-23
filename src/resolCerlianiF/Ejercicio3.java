package resolCerlianiF;

import java.util.Scanner;

public class Ejercicio3 {

    public static void tabla() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese número:");
        int n = sc.nextInt();

        for(int i=1; i<=10; i++)
            System.out.println(n + " x " + i + " = " + (n*i));
    }
}