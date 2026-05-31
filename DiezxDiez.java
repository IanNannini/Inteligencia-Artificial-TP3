import java.util.Random;

public class DiezxDiez {

    static final int FILAS = 10;
    static final int COLUMNAS = 10;
    static final int N = FILAS * COLUMNAS;

    public static void main(String[] args) {
        // 1) Crear patrón original
        int[][] patronOriginal = crearPatronT();

        // 2) Convertir a vector
        int[] patronVector = matrizAVector(patronOriginal);

        // 3) Entrenar red con Hebb
        int[][] pesos = entrenarHebb(patronVector);

        // 4) Crear patrón con ruido
        int[] patronRuidoso = agregarRuido(patronVector, 15); // cambia 15 píxeles

        // 5) Recuperar patrón
        int[] patronRecuperado = recuperar(patronRuidoso, pesos, 10);

        // 6) Mostrar resultados
        System.out.println("PATRON ORIGINAL:");
        imprimirMatriz(vectorAMatriz(patronVector));

        System.out.println("\nPATRON CON RUIDO:");
        imprimirMatriz(vectorAMatriz(patronRuidoso));

        System.out.println("\nPATRON RECUPERADO:");
        imprimirMatriz(vectorAMatriz(patronRecuperado));
    }

    // Figura simple tipo "T"
    public static int[][] crearPatronT() {
        int[][] patron = new int[FILAS][COLUMNAS];

        // llenar fondo con -1
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                patron[i][j] = -1;
            }
        }

        // barra horizontal
        for (int j = 2; j <= 7; j++) {
            patron[1][j] = 1;
        }

        // barra vertical
        for (int i = 1; i <= 7; i++) {
            patron[i][4] = 1;
            patron[i][5] = 1;
        }

        return patron;
    }

    public static int[] matrizAVector(int[][] matriz) {
        int[] vector = new int[N];
        int k = 0;
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                vector[k++] = matriz[i][j];
            }
        }
        return vector;
    }

    public static int[][] vectorAMatriz(int[] vector) {
        int[][] matriz = new int[FILAS][COLUMNAS];
        int k = 0;
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                matriz[i][j] = vector[k++];
            }
        }
        return matriz;
    }

    // Entrenamiento Hebb
    public static int[][] entrenarHebb(int[] patron) {
        int[][] pesos = new int[N][N];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (i != j) {
                    pesos[i][j] = patron[i] * patron[j];
                } else {
                    pesos[i][j] = 0; // diagonal nula
                }
            }
        }

        return pesos;
    }

    // Agrega ruido invirtiendo algunos píxeles
    public static int[] agregarRuido(int[] patron, int cantidadCambios) {
        int[] ruidoso = patron.clone();
        Random random = new Random();

        for (int i = 0; i < cantidadCambios; i++) {
            int pos = random.nextInt(N);
            ruidoso[pos] = ruidoso[pos] * -1;
        }

        return ruidoso;
    }

    // Recuperación iterativa
    public static int[] recuperar(int[] entrada, int[][] pesos, int iteraciones) {
        int[] salida = entrada.clone();

        for (int it = 0; it < iteraciones; it++) {
            for (int i = 0; i < N; i++) {
                int suma = 0;
                for (int j = 0; j < N; j++) {
                    suma += pesos[i][j] * salida[j];
                }
                salida[i] = (suma >= 0) ? 1 : -1;
            }
        }

        return salida;
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (matriz[i][j] == 1) {
                    System.out.print("■ ");
                } else {
                    System.out.print("· ");
                }
            }
            System.out.println();
        }
    }
}