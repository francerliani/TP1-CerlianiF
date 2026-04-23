package resolCerlianiF;

import java.util.Scanner;

public class Ejercicio5 {

    public static void palindromo() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese palabra:");
        String palabra = sc.nextLine();

        String invertida = new StringBuilder(palabra).reverse().toString();

        if(palabra.equalsIgnoreCase(invertida))
            System.out.println("Es palíndromo");
        else
            System.out.println("No es palíndromo");
    }
}
