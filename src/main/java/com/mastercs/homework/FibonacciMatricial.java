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

    private static void logaritmicFibonacci(int n){
        if(n < 0) throw new IllegalArgumentException("The value of n should not be negative");

        if(n == 0) System.out.println(BigInteger.ZERO);

        BigInteger[][] resultMatrix = fastExponentiationMatricial(BASE_MATRIX, n);
        printMatrix(resultMatrix, "Logaritmic Exponentiation Matricial");

    }

    private static void printMatrix(BigInteger[][] matrix, String name) {
        System.out.println(name + ":");
        System.out.println("[" + matrix[0][0] + ", " + matrix[0][1] + "]");
        System.out.println("[" + matrix[1][0] + ", " + matrix[1][1] + "]");
        System.out.println();
    }



    static void main() {
        int[] valoresPrueba = { 0, 1, 5, 10, 20, 30 };

        for(int n : valoresPrueba) {
            BigInteger linearFibonacci = linearFibonacci(n);
            System.out.println("Fibonacci of "  + n + " is: " + linearFibonacci);
        }
    }

}
