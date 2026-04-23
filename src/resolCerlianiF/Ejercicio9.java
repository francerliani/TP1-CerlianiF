package resolCerlianiF;

import java.util.Scanner;

public class Ejercicio9 {

    public static void contarPalabras() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese una frase:");
        String texto = sc.nextLine();

        String[] palabras = texto.trim().split("\\s+");

        System.out.println("Cantidad de palabras: " + palabras.length);
    }
}