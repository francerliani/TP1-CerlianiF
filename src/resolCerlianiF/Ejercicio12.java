package resolCerlianiF;

import java.util.Scanner;
import java.util.Arrays;

public class Ejercicio12 {

    public static void arreglo() {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[5];

        System.out.println("Ingrese 5 números:");

        for(int i=0; i<5; i++)
            numeros[i] = sc.nextInt();

        Arrays.sort(numeros);

        System.out.println("Ordenados mayor a menor:");

        for(int i=4; i>=0; i--)
            System.out.print(numeros[i] + " ");
    }
}