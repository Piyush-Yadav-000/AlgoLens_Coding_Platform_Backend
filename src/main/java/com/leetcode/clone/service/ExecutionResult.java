package com.leetcode.clone.service;

public class ExecutionResult {
    public String output;
    public double cpuTime;
    public long memory;
    public String status;

    public ExecutionResult(String output, double cpuTime, long memory, String status) {
        this.output = output;
        this.cpuTime = cpuTime;
        this.memory = memory;
        this.status = status;
    }
}
