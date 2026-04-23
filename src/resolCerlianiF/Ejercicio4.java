package resolCerlianiF;

import java.util.Scanner;

public class Ejercicio4 {

    public static void contarVocales() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese palabra:");
        String palabra = sc.nextLine().toLowerCase();

        int contador = 0;

        for(char c : palabra.toCharArray()) {

            if("aeiou".indexOf(c) != -1)
                contador++;
        }

        System.out.println("Cantidad de vocales: " + contador);
    }
}