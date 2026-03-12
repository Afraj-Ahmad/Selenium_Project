package com.selenium.demo;

import io.qameta.allure.Allure;
import java.util.HashMap;
import java.util.Map;

public class PerformanceTracker {

    public enum StepStatus {
        PASSED, FAILED, SKIPPED
    }

    private Map<String, Long> startTimes = new HashMap<>();

    public void startStep(String stepName) {
        startTimes.put(stepName, System.currentTimeMillis());
    }

    public void endStep(String stepName, StepStatus status) {
        Long startTime = startTimes.get(stepName);
        if (startTime != null) {
            long duration = System.currentTimeMillis() - startTime;
            Allure.step(stepName + " [" + status.name() + "] - Duration: " + duration + " ms");
            startTimes.remove(stepName);
        } else {
            Allure.step(stepName + " [" + status.name() + "] - Duration: UNKNOWN");
        }
    }
}
