package com.loadbalancer.scheduling;

import java.util.List;

public class RoundRobinAlgorithm {

    private int currentIndex;

    public RoundRobinAlgorithm() {
        this.currentIndex = 0;
    }

    public String schedule(String requestType, Object requestPayload) {
        List<String> servers = List.of("Server1", "Server2", "Server3", "Server4");

        // Select the next server in the round-robin sequence
        String selectedServer = servers.get(currentIndex);
        currentIndex = (currentIndex + 1) % servers.size();

        return "Processed request using Round Robin on " + selectedServer + ": " + requestPayload.toString();
    }
}
