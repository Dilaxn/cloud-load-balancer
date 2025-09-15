package com.loadbalancer.scheduling;

import java.util.LinkedList;
import java.util.Queue;

public class FCFSAlgorithm {

    private final Queue<Object> requestQueue;

    public FCFSAlgorithm() {
        this.requestQueue = new LinkedList<>();
    }

    public String schedule(String requestType, Object requestPayload) {
        // Add the request to the queue
        requestQueue.add(requestPayload);

        // Process the request (simulate processing)
        Object processedRequest = requestQueue.poll();
        return "Processed request using FCFS: " + processedRequest.toString();
    }
}
