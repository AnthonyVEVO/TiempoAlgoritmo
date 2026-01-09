
package ec.edu.espoch.mayordenumeros;

//Pao3 TI
//@author Anthony Moreira
 
public class MayorDeNumeros {
       
   
    static final int REPETICIONES = 10;

    public static void main(String[] args) {

        int a = 5;
        int b = 6;

        int[] escenarios = {10, 20, 30, 40, 50};

        // Warm-up JVM
        for (int i = 0; i < 1000; i++) {
            anthony(a, b);
            jair(a, b);
        }

        System.out.println("N\tAnthony (if-else)\tJair (Math.max)");
        System.out.println("------------------------------------------------");

        for (int n : escenarios) {

            long tiempoAnthony = promedioAnthony(a, b, n);
            long tiempoJair = promedioJair(a, b, n);

            System.out.println(
                n + "\t" + tiempoAnthony + " ns\t\t" + tiempoJair + " ns"
            );
        }
    }

    // ================= PROMEDIOS =================

    public static long promedioAnthony(int a, int b, int n) {
        long total = 0;

        for (int i = 0; i < REPETICIONES; i++) {
            long inicio = System.nanoTime();
            for (int j = 0; j < n; j++) {
                anthony(a, b);
            }
            total += System.nanoTime() - inicio;
        }

        return total / REPETICIONES;
    }

    public static long promedioJair(int a, int b, int n) {
        long total = 0;

        for (int i = 0; i < REPETICIONES; i++) {
            long inicio = System.nanoTime();
            for (int j = 0; j < n; j++) {
                jair(a, b);
            }
            total += System.nanoTime() - inicio;
        }

        return total / REPETICIONES;
    }

    // ================= ALGORITMOS =================

    // Anthony - if else
    public static int anthony(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    // Jair - Math.max
    public static int jair(int a, int b) {
        return Math.max(a, b);
    }
}
