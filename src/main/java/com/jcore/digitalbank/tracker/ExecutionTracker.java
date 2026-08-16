package com.jcore.digitalbank.tracker;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ExecutionTracker {
    private final List steps = new ArrayList<>();

    public void addStep(String step) {
        steps.add(step);
    }

    public List getSteps() {
        return steps;
    }

    public void reset() {
        steps.clear();
    }

}
