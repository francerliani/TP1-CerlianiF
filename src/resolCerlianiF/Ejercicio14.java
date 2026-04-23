package resolCerlianiF;

import java.util.ArrayList;

public class Ejercicio14 {

    public static void mostrar(ArrayList<ArrayList<Integer>> matriz) {

        for (ArrayList<Integer> fila : matriz) {

            for (Integer num : fila)
                System.out.print(num + " ");

            System.out.println();
        }
    }

    public static void quitarCeros() {

        int[][] original = {

            {1,2,0,3,0,7},
            {0,0,0,0},
            {0,6,9,8,0,9,6},
            {0,0,0,0,7,9,0,0},
            {0,0,0,0,0},
            {8,7,0,8,9,0,8}
        };

        ArrayList<ArrayList<Integer>> resultado = new ArrayList<>();

        for(int i = 0; i < original.length; i++) {

            ArrayList<Integer> nuevaFila = new ArrayList<>();

            for(int j = 0; j < original[i].length; j++) {

                if(original[i][j] != 0)
                    nuevaFila.add(original[i][j]);
            }

            if(!nuevaFila.isEmpty())
                resultado.add(nuevaFila);
        }

        System.out.println("Matriz resultante:");

        mostrar(resultado);
    }
}