package com.mastercs.homework;

import java.math.BigInteger;

public class FibonacciMatricial {
    /**
     * Base Fibonacci Matrix
     * [[0, 1]
     *  [1, 1]]
     */
    private static final BigInteger[][] BASE_MATRIX = new BigInteger[][] {
            {BigInteger.ZERO, BigInteger.ONE},
            {BigInteger.ONE, BigInteger.ONE}
    };

    /**
     * Identity Matrix
     *  [[1, 0]
     *   [0, 1]]
      */
    private static final BigInteger[][] IDENTITY_MATRIX = new BigInteger[][] {
            {BigInteger.ONE, BigInteger.ZERO},
            {BigInteger.ZERO, BigInteger.ONE}
    };

    /**
     *  This method performs a copy of a 2x2 matrix to avoid
     *  any modification in the original matrix
     * @param matrix: matrix to be cloned
     * @return clone of the input matrix
     */
    private static BigInteger[][] cloneMatrix(BigInteger[][] matrix) {
        BigInteger[][] clone = new BigInteger[2][2];
        clone[0][0] = matrix[0][0];
        clone[0][1] = matrix[0][1];
        clone[1][0] = matrix[1][0];
        clone[1][1] = matrix[1][1];
        return clone;
    }

    /**
     *
     * @param A: Matrix A
     * @param B: Matrix B
     * @return : The product of the matrices A and B
     */
    private static BigInteger[][] multiplyMatrices(BigInteger[][] A, BigInteger[][] B){
        BigInteger[][] result = new BigInteger[2][2];
        // first row x first column
        result[0][0] =  A[0][0].multiply(B[0][0]).add(A[0][1].multiply(B[1][0]));
        // firs row x second column
        result[0][1] = A[0][0].multiply(B[0][1]).add(A[0][1].multiply(B[1][1]));
        // second row x first column
        result[1][0] = A[1][0].multiply(B[0][0]).add(A[1][1].multiply(B[1][0]));
        // second row x second column
        result[1][1] = A[1][0].multiply(B[0][1]).add(A[1][1].multiply(B[1][1]));

        return result;
    }

    private static BigInteger linearFibonacci(int n){
        if(n < 0) throw new IllegalArgumentException("The value of n should not be negative");
        if(n == 0) return BigInteger.ZERO;
        if(n == 1) return BigInteger.ONE;

        BigInteger[][] baseMatrix = cloneMatrix(BASE_MATRIX);
        BigInteger[][] identityMatrix = IDENTITY_MATRIX.clone();

        for (int i = 0; i < n; i++) {
            identityMatrix = multiplyMatrices(identityMatrix, baseMatrix);
        }

        return identityMatrix[0][1];
    }

    private static BigInteger[][] fastExponentiationMatricial(BigInteger[][] matrix, int n){
        if (n == 0)
            return cloneMatrix(IDENTITY_MATRIX);

        if(n == 1) return cloneMatrix(matrix);

        if(n % 2 == 0) {
            BigInteger[][] halfMatrix = fastExponentiationMatricial(matrix, n/2);
            return multiplyMatrices(halfMatrix, halfMatrix);
        } else {
            BigInteger[][] halfMatrix = fastExponentiationMatricial(matrix, (n -1)/2);
            BigInteger[][] temporalMatrix = multiplyMatrices(halfMatrix, halfMatrix);
            return multiplyMatrices(temporalMatrix, matrix);
        }
    }

    private static BigInteger logaritmicFibonacci(int n){
        if(n < 0) throw new IllegalArgumentException("The value of n should not be negative");

        if(n == 0) {
            System.out.println(BigInteger.ZERO);
            return BigInteger.ZERO;
        }

        BigInteger[][] resultMatrix = fastExponentiationMatricial(BASE_MATRIX, n);
        return resultMatrix[0][1];
    }

    private static void printMatrix(BigInteger[][] matrix, String name) {
        System.out.println(name + ":");
        System.out.println("[" + matrix[0][0] + ", " + matrix[0][1] + "]");
        System.out.println("[" + matrix[1][0] + ", " + matrix[1][1] + "]");
        System.out.println();
    }



    static void main() {
        demostrarFibonacci();
    }

    public static void demostrarFibonacci() {
        System.out.println("=== CÁLCULO DE NÚMEROS DE FIBONACCI EN JAVA ===");
        System.out.println();

        // Valores de prueba pequeños
        int[] valoresPrueba = { 0, 1, 5, 10, 20, 30 };

        System.out.println("Comparación de métodos para valores pequeños:");
        System.out.println("n\tLineal\t\tLogarítmico\t¿Iguales?");
        System.out.println("------------------------------------------------");

        for (int n : valoresPrueba) {
            BigInteger fibLineal = linearFibonacci(n);
            BigInteger fibLog = logaritmicFibonacci(n);
            boolean iguales = fibLineal.equals(fibLog);

            System.out.printf("%d\t%-10s\t%-10s\t%b%n",
                    n, fibLineal, fibLog, iguales);
        }

        System.out.println();

        // Valores grandes para demostrar la diferencia de rendimiento
        int[] valoresGrandes = { 40, 50, 100, 1000, 10000 };

        System.out.println("Comparación de rendimiento para valores grandes:");
        System.out.println("n\tMétodo\t\tResultado\t\tTiempo");
        System.out.println("--------------------------------------------------------");


        Temporizador temp = new Temporizador();

        for (int n : valoresGrandes) {
            // Método logarítmico
            temp.empezar();
            BigInteger resultadoLog = logaritmicFibonacci(n);
            long tiempoLog = temp.detener();

            System.out.printf("%d\tLogarítmico\t%-20s\t%s%n",
                    n,
                    resultadoLog.toString().length() > 15 ? resultadoLog.toString().substring(0, 15) + "..."
                            : resultadoLog.toString(),
                    Temporizador.formatearTiempo(tiempoLog));

            // Para valores no muy grandes, también probamos el método lineal
            if (n <= 40) {
                temp.empezar();
                BigInteger resultadoLin = linearFibonacci(n);
                long tiempoLin = temp.detener();

                System.out.printf("%d\tLineal\t\t%-20s\t%s%n",
                        n, resultadoLin.toString(),
                        Temporizador.formatearTiempo(tiempoLin));
            }
        }

        System.out.println();

        // Demostración de exponenciación rápida para números
        System.out.println("Demostración de exponenciación rápida:");
        BigInteger base = BigInteger.valueOf(2);
        int exponente = 100;

        temp.empezar();
        BigInteger resultado = FastExponentiation.fastExponentiation(base, exponente);
        long tiempo = temp.detener();

        System.out.printf("%d^%d = %s%n", base, exponente,
                resultado.toString().length() > 50 ? resultado.toString().substring(0, 50) + "..."
                        : resultado.toString());
        System.out.println("Tiempo: " + Temporizador.formatearTiempo(tiempo));

        // Verificación
        BigInteger verificacion = base.pow(exponente);
        System.out.println("Verificación: " + resultado.equals(verificacion));

        System.out.println();

        // Demostración de la propiedad matricial
        System.out.println("Demostración de la propiedad matricial para n=5:");
        BigInteger[][] matrizElevada = fastExponentiationMatricial(BASE_MATRIX, 5);
        printMatrix(matrizElevada, "[[0,1],[1,1]]^5");

        System.out.println("Según la propiedad, debería ser:");
        System.out.println("[[f₄, f₅], [f₅, f₆]] = [[3, 5], [5, 8]]");
        System.out.println("f₄ = " + logaritmicFibonacci(4) + ", f₅ = " +
                logaritmicFibonacci(5) + ", f₆ = " + logaritmicFibonacci(6));
    }

}
