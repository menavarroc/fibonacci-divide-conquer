package com.mastercs.homework;

public class Temporizador {

    private long inicio;

    public void empezar() {
        inicio = System.nanoTime();
    }

    public long detener() {
        return System.nanoTime() - inicio;
    }

    public static String formatearTiempo(long nanos) {
        if (nanos < 1000) {
            return nanos + " ns";
        } else if (nanos < 1_000_000) {
            return String.format("%.3f μs", nanos / 1000.0);
        } else if (nanos < 1_000_000_000) {
            return String.format("%.3f ms", nanos / 1_000_000.0);
        } else {
            return String.format("%.3f s", nanos / 1_000_000_000.0);
        }
    }
}
