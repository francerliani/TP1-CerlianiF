package resolCerlianiF;

import java.util.Scanner;

public class Ejercicio7 {

    public static void menu() {

        Scanner sc = new Scanner(System.in);

        int opcion;

        do {

            System.out.println("1- Sumar");
            System.out.println("2- Restar");
            System.out.println("3- Salir");

            opcion = sc.nextInt();

            if(opcion == 1) {

                System.out.println("Ingrese dos números:");
                int a = sc.nextInt();
                int b = sc.nextInt();

                System.out.println("Resultado: " + (a+b));
            }

            else if(opcion == 2) {

                System.out.println("Ingrese dos números:");
                int a = sc.nextInt();
                int b = sc.nextInt();

                System.out.println("Resultado: " + (a-b));
            }

        } while(opcion != 3);
    }
}