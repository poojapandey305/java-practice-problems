package org.example;

public class PracticeProblems {


//sleepIn practice
    // The parameter weekday is true if it is a weekday, and the parameter vacation is true if we are on vacation. We sleep in if it is not a weekday or we're on vacation. Return true if we sleep in.


    //sleepIn(false, false) → true
    //sleepIn(true, false) → false
    //sleepIn(false, true) → true

    public static boolean sleepIn(boolean weekday, boolean vacation) {
        return !weekday || vacation;
    }


//-----------------Problem: monkeyTrouble
    //
    //We have two monkeys, aSmile and bSmile.
    //We are in trouble if both are smiling OR neither is smiling.
    //Return true if we are in trouble.
    //
    //Examples:
    //
    //monkeyTrouble(true, true) → true
    //monkeyTrouble(false, false) → true
    //monkeyTrouble(true, false) → false

    public static boolean monkeyTrouble(boolean aSmile, boolean bSmile) {
        if ((aSmile == true) && (bSmile == true)) {
            return true;
        } else if ((aSmile == false) && (bSmile == true)) {
            return false;

        } else if ((aSmile == true) && (bSmile == false)) {
            return false;
        } else if ((aSmile == false) && (bSmile == false)) {
            return true;
        } else
            return false;

    }


    //Given two int values, return their sum.
// Unless the two values are the same, then return double their sum.
// sumDouble(1, 2) → 3 sumDouble(3, 2) → 5 sumDouble(2, 2) → 8


    public static int sumDouble(int a, int b) {
        int sum = a + b;
        if (a == b) {
            return 2 * sum;
        } else {
            return sum;
        }

    //public static int sumDouble(int a, int b) {
        //int sum = a + b;
       // return (a == b) ? 2 * sum : sum;
    }

    //Given an int n, return the absolute difference between n and 21,
// except return double the absolute difference if n is over 21.
// diff21(19) → 2
// diff21(10) → 11
// diff21(21) → 0

    public static int diff21(int n) {
        if (n >= 21) {
            return 2 * (21 - n);
        } else return 21 - n;

    }


    //Given an int n, return true if it is within 10 of 100 or 200. Note: Math.abs(num) computes the absolute value of a number.

    //nearHundred(93) → true
    //nearHundred(90) → true
    //nearHundred(89) → false
    public static boolean nearHundred(int n) {
        if ((Math.abs(100 - n) <= 10) || (Math.abs(200 - n) <= 10)) {
            return true;
        } else
            return false;
    }

    //We have a loud talking parrot. The "hour" parameter is the current hour time in the range 0..23.
    // We are in trouble if the parrot is talking and the hour is before 7 or after 20.
    // Return true if we are in trouble.


    //parrotTrouble(true, 6) → true
    //parrotTrouble(true, 7) → false
    //parrotTrouble(false, 6) → false

    public static boolean parrotTrouble(boolean talking, int hour) {
        if (talking) {
            if ((hour < 7) || (hour < 20)) {
                return true;
            } else
                return
                        false;
        } else {
            return false;
        }
    }
}







