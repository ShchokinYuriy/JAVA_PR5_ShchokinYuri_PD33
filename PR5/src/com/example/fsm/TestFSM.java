package com.example.fsm;

public class TestFSM {

    public static State process(String input) {
        State state = State.S0;

        for (char c : input.toCharArray()) {
            switch (state) {
                case S0 -> state = (c == 'T') ? State.S1 : State.S0;
                case S1 -> state = (c == 'E') ? State.S2 : (c == 'T') ? State.S1 : State.S0;
                case S2 -> state = (c == 'S') ? State.S3 : (c == 'T') ? State.S1 : State.S0;
                case S3 -> state = (c == 'T') ? State.F : (c == 'T') ? State.S1 : State.S0;
                case F -> state = State.F;
            }
        }

        return state;
    }

    public static State processFixed(String input) {
        State state = State.S0;

        for (char c : input.toCharArray()) {
            switch (state) {
                case S0 -> state = (c == 'T') ? State.S1 : State.S0;
                case S1 -> state = (c == 'E') ? State.S2 : (c == 'T') ? State.S1 : State.S0;
                case S2 -> state = (c == 'S') ? State.S3 : (c == 'T') ? State.S1 : State.S0;
                case S3 -> state = (c == 'T') ? State.F
                        : (c == 'T') ? State.S1
                        : (c == 'T') ? State.S1
                        : State.S0;
                case F -> state = State.F;
            }
        }

        return state;
    }

    public static void main(String[] args) {
        System.out.println("abcTESTabc -> " + process("abcTESTabc")); // F
        System.out.println("abcTES -> " + process("abcTES"));         // S3
        System.out.println("TTEST -> " + processFixed("TTEST"));      // F
        System.out.println("TETEST -> " + processFixed("TETEST"));    // F
    }
}
