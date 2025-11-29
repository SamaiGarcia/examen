public class MatricesMaximos {

    //  recibe dos matrices y devuelve la matriz de máximos
    public static int[][] matrizMaximos(int[][] matrizA, int[][] matrizB) {
        int filas = matrizA.length;
        int columnas = matrizA[0].length;

        int[][] matrizResultado = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                // Guardar el mayor de los dos valores en la posición (i,j)
                matrizResultado[i][j] = Math.max(matrizA[i][j], matrizB[i][j]);
            }
        }

        return matrizResultado;
    }

    //  muestra una matriz por pantalla
    public static void mostrarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t"); 
            }
            System.out.println(); 
        }
    }

    //  Main
    public static void main(String[] args) {
        // Declarar y rellenar dos matrices de forma fija
        int[][] matriz1 = {
            {3, 8, 5},
            {2, 7, 9},
            {4, 1, 6}
        };

        int[][] matriz2 = {
            {5, 2, 7},
            {9, 3, 4},
            {0, 8, 10}
        };

        // Calcular la matriz de máximos
        int[][] matrizMax = matrizMaximos(matriz1, matriz2);

        // Mostrar  resultante
        System.out.println("=== Matriz de máximos ===");
        mostrarMatriz(matrizMax);
    }
}
