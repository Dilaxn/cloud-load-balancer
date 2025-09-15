package com.loadbalancer.scheduling;

import java.util.PriorityQueue;

public class PriorityAlgorithm {

    private static class Request implements Comparable<Request> {
        private final int priority;
        private final Object payload;

        public Request(int priority, Object payload) {
            this.priority = priority;
            this.payload = payload;
        }

        public int getPriority() {
            return priority;
        }

        public Object getPayload() {
            return payload;
        }

        @Override
        public int compareTo(Request other) {
            return Integer.compare(this.priority, other.priority);
        }

        @Override
        public String toString() {
            return "Priority: " + priority + ", Payload: " + payload;
        }
    }

    private final PriorityQueue<Request> requestQueue;

    public PriorityAlgorithm() {
        this.requestQueue = new PriorityQueue<>();
    }

    public String schedule(String requestType, Object requestPayload) {
        // Add the request to the priority queue
        requestQueue.add(new Request(1, requestPayload));

        // Process the highest priority request
        Request processedRequest = requestQueue.poll();
        return "Processed request using Priority Scheduling: " + processedRequest.toString();
    }
}
