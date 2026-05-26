package com.example;

public class Main {

    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance("Modulo1");
        Logger logger2 = Logger.getInstance("Modulo2");

        logger1.info("Mensagem do logger1");
        logger2.warn("Mensagem do logger2");
        logger2.error("Erro do logger2");

        System.out.println();
        System.out.println("logger1 == logger2? " + (logger1 == logger2));
        System.out.println("hashCode logger1: " + System.identityHashCode(logger1));
        System.out.println("hashCode logger2: " + System.identityHashCode(logger2));
    }
}
