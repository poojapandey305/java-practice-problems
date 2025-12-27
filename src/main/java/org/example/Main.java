package org.example;


public class Main {
    public static void main(String[] args) {



                System.out.println(PracticeProblems.sleepIn(false, false));
                System.out.println(PracticeProblems.monkeyTrouble(true, true));
                System.out.println(PracticeProblems.sumDouble(2, 2));
                System.out.println(PracticeProblems.diff21(19));
                System.out.println(PracticeProblems.nearHundred(93));
                System.out.println(PracticeProblems.parrotTrouble(true, 6));




        // monkeyTrouble tests
        System.out.println("\nmonkeyTrouble tests:");
        System.out.println(PracticeProblems.monkeyTrouble(true, true));   // true
        System.out.println(PracticeProblems.monkeyTrouble(false, false)); // true
        System.out.println(PracticeProblems.monkeyTrouble(true, false));  // false

        // sumDouble tests
        System.out.println("\nsumDouble tests:");
        System.out.println(PracticeProblems.sumDouble(1, 2)); // 3
        System.out.println(PracticeProblems.sumDouble(2, 2)); // 8

        // diff21 tests
        System.out.println("\ndiff21 tests:");
        System.out.println(PracticeProblems.diff21(19)); // 2
        System.out.println(PracticeProblems.diff21(10)); // 11
        System.out.println(PracticeProblems.diff21(21)); // 0

        // nearHundred tests
        System.out.println("\nnearHundred tests:");
        System.out.println(PracticeProblems.nearHundred(93)); // true
        System.out.println(PracticeProblems.nearHundred(89)); // false

        // parrotTrouble tests
        System.out.println("\nparrotTrouble tests:");
        System.out.println(PracticeProblems.parrotTrouble(true, 6));  // true
        System.out.println(PracticeProblems.parrotTrouble(true, 7));  // false
        System.out.println(PracticeProblems.parrotTrouble(false, 6)); // false
    }
}
