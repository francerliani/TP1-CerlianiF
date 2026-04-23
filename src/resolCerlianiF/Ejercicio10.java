package resolCerlianiF;

import java.util.Scanner;

public class Ejercicio10 {

    public static void validarPassword() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese contraseña:");
        String pass = sc.nextLine();

        int mayus = 0;
        int minus = 0;
        int numeros = 0;

        for(char c : pass.toCharArray()) {

            if(Character.isUpperCase(c))
                mayus++;

            else if(Character.isLowerCase(c))
                minus++;

            else if(Character.isDigit(c))
                numeros++;
        }

        if(pass.length() >= 8 && mayus >= 2 && minus >= 3 && numeros >= 2)
            System.out.println("Contraseña segura");
        else
            System.out.println("Contraseña NO segura");
    }
}