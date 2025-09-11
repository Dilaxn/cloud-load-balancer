package com.loadbalancer.services;

import com.loadbalancer.scheduling.FCFSAlgorithm;
import com.loadbalancer.scheduling.RoundRobinAlgorithm;
import com.loadbalancer.scheduling.PriorityAlgorithm;

import java.util.List;

public class LoadBalancerService {

    private final FCFSAlgorithm fcfsScheduler;
    private final RoundRobinAlgorithm roundRobinScheduler;
    private final PriorityAlgorithm priorityScheduler;

    private int currentSchedulerIndex = 0;

    public LoadBalancerService() {
        this.fcfsScheduler = new FCFSAlgorithm();
        this.roundRobinScheduler = new RoundRobinAlgorithm();
        this.priorityScheduler = new PriorityAlgorithm();
    }

    // Distribute requests using the selected algorithm
    public String distributeRequest(String requestType, Object requestPayload) {
        switch (currentSchedulerIndex) {
            case 0:
                return fcfsScheduler.schedule(requestType, requestPayload);
            case 1:
                return roundRobinScheduler.schedule(requestType, requestPayload);
            case 2:
                return priorityScheduler.schedule(requestType, requestPayload);
            default:
                throw new IllegalArgumentException("Invalid scheduler index.");
        }
    }

    // Rotate the scheduling algorithm
    public void switchScheduler() {
        currentSchedulerIndex = (currentSchedulerIndex + 1) % 3;
    }
}
