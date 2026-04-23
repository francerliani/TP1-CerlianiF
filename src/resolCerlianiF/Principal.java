package resolCerlianiF;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Seleccione ejercicio (1-14): ");
        int opcion = sc.nextInt();

        switch(opcion) {

            case 1:
                Ejercicio1.saludar(args);
                break;

            case 2:
                Ejercicio2.numeroPar(args);
                break;

            case 3:
                Ejercicio3.tabla();
                break;

            case 4:
                Ejercicio4.contarVocales();
                break;

            case 5:
                Ejercicio5.palindromo();
                break;

            case 6:
                Ejercicio6.adivinar();
                break;

            case 7:
                Ejercicio7.menu();
                break;

            case 8:
                Ejercicio8.conversor();
                break;

            case 9:
                 Ejercicio9.contarPalabras();
                break;

            case 10:
                Ejercicio10.validarPassword();
                break;

            case 11:
            Ejercicio11.fibonacci();
            break;

            case 12:
            Ejercicio12.arreglo();
            break;

            case 13:
            Ejercicio13.notas();
            break;

            case 14:
            Ejercicio14.quitarCeros();
            break;
            
            default:
                System.out.println("Ejercicio invalido");
        }

        sc.close();
    }
}