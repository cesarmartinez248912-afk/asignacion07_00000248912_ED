package pruebas;

import implementaciones.SolucionEcuaciones;

public class PruebaSolucionEcuaciones {

    public static void main(String[] args) {
        SolucionEcuaciones solver = new SolucionEcuaciones();

        System.out.println("\n");
        System.out.println("METODO DE ELIMINACION DE GAUSS");
        System.out.println("\n");
        double[][] sistema1 = {
                {3, 4, 3, 10},
                {1, 5, -1, 7},
                {6, 3, 7, 15}
        };
        solver.despliegaMatrizAmpliada(sistema1);
        double[] sol1 = solver.eliminacionGauss(sistema1);
        solver.despliegaSolucion(sol1);

        System.out.println("\n");
        System.out.println("METODO DE GAUSS-JORDAN");
        System.out.println("\n");
        double[][] sistema2 = {
                {3, 2, -5, 0},
                {2, -3, 1, 0},
                {1, 4, -1, 4}
        };
        solver.despliegaMatrizAmpliada(sistema2);
        double[] sol2 = solver.gaussJordan(sistema2);
        solver.despliegaSolucion(sol2);

        System.out.println("\n");
        System.out.println("INVERSION DE MATRIZ POR GAUSS-JORDAN");
        System.out.println("\n");
        double[][] matriz = {
                {1, 3, 2, 1},
                {4, 2, 1, 2},
                {2, 1, 2, 3},
                {1, 2, 4, 1}
        };
        System.out.println("Matriz Original:");
        solver.despliegaMatriz(matriz);
        double[][] inversa = solver.invierte(matriz);
        System.out.println("\nMatriz Inversa:");
        solver.despliegaMatriz(inversa);

        System.out.println("\n");
        System.out.println("METODO DE GAUSS-SEIDEL");
        System.out.println("\n");
        double[][] sistema3 = {
                {7, 1, -1, 2, 3},
                {1, 8, 0, -2, -5},
                {-1, 0, 4, -1, 4},
                {2, -4, -1, 6, 1}
        };
        solver.despliegaMatrizAmpliada(sistema3);
        double[] sol3 = solver.gaussSeidel(sistema3, 0.01);
        solver.despliegaSolucion(sol3);
        System.out.println("Iteraciones: " + solver.getIteraciones());

        System.out.println("\n");
        System.out.println("FIN DEL PROGRAMA");
        System.out.println("\n");
    }
}