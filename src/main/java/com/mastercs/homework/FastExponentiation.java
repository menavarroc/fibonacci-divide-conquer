package com.mastercs.homework;

import java.math.BigInteger;

public class FastExponentiation {
    static BigInteger fastExponentiation(BigInteger a, int n) {
        if(n < 0) throw new IllegalArgumentException("The value of n should not be negative");

        if (n == 0) return BigInteger.ONE;

        if(n % 2 == 0){
            BigInteger halfPower = fastExponentiation(a, n / 2);
            return halfPower.multiply(halfPower);
        } else {
            BigInteger halfPower = fastExponentiation(a, (n - 1) / 2);
            return a.multiply(halfPower).multiply(halfPower);
        }

    }
}
