package com.example.fsm;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Перевірка базового автомата ===");
        System.out.println("abcTESTabc -> " + TestFSM.process("abcTESTabc")); // F
        System.out.println("abcTES -> " + TestFSM.process("abcTES"));         // S3

        System.out.println("\n=== Перевірка покращеного автомата ===");
        System.out.println("TTEST -> " + TestFSM.processFixed("TTEST"));      // F
        System.out.println("TETEST -> " + TestFSM.processFixed("TETEST"));    // F
        System.out.println("TTTEST -> " + TestFSM.processFixed("TTTEST"));    // F
    }
}
