package implementaciones;

public class SolucionEcuaciones {

    private int iteraciones;

    public double[] eliminacionGauss(double a[][]) {
        eliminacionAdelante(a);
        return sustitucionAtras(a);
    }

    public void eliminacionAdelante(double a[][]) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            pivotea(a, i);
            for (int k = i + 1; k < n; k++) {
                double factor = a[k][i] / a[i][i];
                for (int j = i; j < n + 1; j++) {
                    a[k][j] = a[k][j] - factor * a[i][j];
                }
            }
        }
    }

    public void pivotea(double a[][], int i) {
        int n = a.length;
        int maxRow = i;
        for (int k = i + 1; k < n; k++) {
            if (Math.abs(a[k][i]) > Math.abs(a[maxRow][i])) {
                maxRow = k;
            }
        }
        double[] temp = a[i];
        a[i] = a[maxRow];
        a[maxRow] = temp;
    }

    public double[] sustitucionAtras(double a[][]) {
        int n = a.length;
        double[] x = new double[n];
        for (int i = n - 1; i >= 0; i--) {
            x[i] = a[i][n];
            for (int j = i + 1; j < n; j++) {
                x[i] = x[i] - a[i][j] * x[j];
            }
            x[i] = x[i] / a[i][i];
        }
        return x;
    }

    public void despliegaMatrizAmpliada(double a[][]) {
        int n = a.length;
        System.out.println("Matriz Ampliada:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n + 1; j++) {
                System.out.printf("%10.6f ", a[i][j]);
            }
            System.out.println();
        }
    }

    public void despliegaSolucion(double x[]) {
        System.out.println("Solucion:");
        for (int i = 0; i < x.length; i++) {
            System.out.printf("x[%d] = %10.6f\n", i + 1, x[i]);
        }
    }

    public double[] gaussJordan(double a[][]) {
        int n = a.length;

        for (int i = 0; i < n; i++) {
            pivotea(a, i);

            double pivote = a[i][i];
            for (int j = 0; j < n + 1; j++) {
                a[i][j] = a[i][j] / pivote;
            }

            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = a[k][i];
                    for (int j = 0; j < n + 1; j++) {
                        a[k][j] = a[k][j] - factor * a[i][j];
                    }
                }
            }
        }

        double[] x = new double[n];
        for (int i = 0; i < n; i++) {
            x[i] = a[i][n];
        }
        return x;
    }

    public double[][] invierte(double a[][]) {
        int n = a.length;
        double[][] ampliada = ampliaMatriz(a);

        for (int i = 0; i < n; i++) {
            pivoteaInv(ampliada, i);

            double pivote = ampliada[i][i];
            for (int j = 0; j < 2 * n; j++) {
                ampliada[i][j] = ampliada[i][j] / pivote;
            }

            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = ampliada[k][i];
                    for (int j = 0; j < 2 * n; j++) {
                        ampliada[k][j] = ampliada[k][j] - factor * ampliada[i][j];
                    }
                }
            }
        }

        double[][] inversa = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                inversa[i][j] = ampliada[i][j + n];
            }
        }
        return inversa;
    }

    public double[][] ampliaMatriz(double a[][]) {
        int n = a.length;
        double[][] ampliada = new double[n][2 * n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                ampliada[i][j] = a[i][j];
            }
            for (int j = n; j < 2 * n; j++) {
                if (j - n == i) {
                    ampliada[i][j] = 1.0;
                } else {
                    ampliada[i][j] = 0.0;
                }
            }
        }
        return ampliada;
    }

    public void pivoteaInv(double ampliada[][], int i) {
        int n = ampliada.length;
        int maxRow = i;
        for (int k = i + 1; k < n; k++) {
            if (Math.abs(ampliada[k][i]) > Math.abs(ampliada[maxRow][i])) {
                maxRow = k;
            }
        }
        double[] temp = ampliada[i];
        ampliada[i] = ampliada[maxRow];
        ampliada[maxRow] = temp;
    }

    public void despliegaMatriz(double a[][]) {
        int n = a.length;
        System.out.println("Matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.printf("%10.6f ", a[i][j]);
            }
            System.out.println();
        }
    }

    public double[] gaussSeidel(double a[][], double eaMax) {
        int n = a.length;
        double[] x = new double[n];
        double[] xViejo = new double[n];
        double ea;
        iteraciones = 0;

        do {
            iteraciones++;
            for (int i = 0; i < n; i++) {
                xViejo[i] = x[i];
            }

            for (int i = 0; i < n; i++) {
                double suma = a[i][n];
                for (int j = 0; j < n; j++) {
                    if (j != i) {
                        suma = suma - a[i][j] * x[j];
                    }
                }
                x[i] = suma / a[i][i];
            }

            ea = 0.0;
            for (int i = 0; i < n; i++) {
                if (x[i] != 0.0) {
                    double errorActual = Math.abs((x[i] - xViejo[i]) / x[i]) * 100.0;
                    if (errorActual > ea) {
                        ea = errorActual;
                    }
                }
            }

        } while (ea > eaMax && iteraciones < 1000);

        return x;
    }

    public int getIteraciones() {
        return iteraciones;
    }
}