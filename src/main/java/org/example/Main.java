package org.example;

import java.util.Random;

public class Main {
    public static void main(String[] args) {


        HealthTracker healthChecker = new HealthTracker(5, 0.8);

        for (int i = 1; i <= 20; i++) {

            boolean requestSucceeded = Math.random() < 0.5;


            if (requestSucceeded) {
                System.out.println("Request " + i + ": SUCCESS");
                healthChecker.didSucceed();
            } else {
                System.out.println("Request " + i + ": FAIL");
                healthChecker.didFail();
            }
        }
    }
}