package com.mastercs.homework;

public class FastExponentiation {
    static int fastExponentiation(int a, int n) {
        if(n < 0) throw new IllegalArgumentException("The value of n should not be negative");

        if (n == 0) return 1;

        if(n % 2 == 0){
            int halfPower = fastExponentiation(a, n / 2);
            return halfPower * halfPower;
        } else {
            int halfPower = fastExponentiation(a, (n - 1) / 2);
            return a * halfPower * halfPower;
        }

    }

    static void main() {
        int result = fastExponentiation(5,8);
        System.out.println(result);
    }

}
