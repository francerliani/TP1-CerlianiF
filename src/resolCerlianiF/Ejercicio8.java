package resolCerlianiF;

import java.util.Scanner;

public class Ejercicio8 {

    public static void conversor() {

        Scanner sc = new Scanner(System.in);

        System.out.println("1- Celsius a Fahrenheit");
        System.out.println("2- Fahrenheit a Celsius");

        int opcion = sc.nextInt();

        if(opcion == 1) {

            System.out.println("Ingrese Celsius:");
            double c = sc.nextDouble();

            double f = (c * 9/5) + 32;

            System.out.println("Resultado: " + f);

        } else {

            System.out.println("Ingrese Fahrenheit:");
            double f = sc.nextDouble();

            double c = (f - 32) * 5/9;

            System.out.println("Resultado: " + c);
        }
    }
}