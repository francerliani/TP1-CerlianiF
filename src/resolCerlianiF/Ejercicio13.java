package resolCerlianiF;

public class Ejercicio13 {

    public static void notas() {

        String[] nombres = {"Ana", "Luis", "Pedro"};

        double[][] notas = {

            {8,7,9},
            {6,5,7},
            {9,8,10}
        };

        for(int i=0; i<3; i++) {

            double suma = 0;

            for(int j=0; j<3; j++)
                suma += notas[i][j];

            double promedio = suma / 3;

            System.out.println(nombres[i] + " promedio: " + promedio);
        }
    }
}