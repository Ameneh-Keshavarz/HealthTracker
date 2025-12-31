package org.example;

public class HealthTracker {

    private final int windowSize;
    private final double targetSuccessRate;

    private int total = 0;
    private int successes = 0;

    public HealthTracker(int windowSize, double targetSuccessRate) {
        this.windowSize = windowSize;
        this.targetSuccessRate = targetSuccessRate;
    }

    public void didSucceed() {
        total++;
        successes++;
        checkHealth();
    }

    public void didFail() {
        total++;
        checkHealth();
    }

    private void checkHealth() {
        if (total < windowSize) {
            return;
        }

        double successRate = (double) successes / total;

        if (successRate < targetSuccessRate) {
            System.out.println("Unhealthy");
        }
        else
            System.out.println("healthy");

        total = 0;
        successes = 0;
    }
}

/*
Constructor takes window size and target success rate
Two functions: didSucceed() and didFail()
Each time we get new data, check if we think the server is healthy based on the window and target success rate
If healthy, do nothing
If unhealthy, print "Unhealthy"
 */