package org.example;

public class MonitoringSystem {
    public String systemName;

    public MonitoringSystem(String systemName) {
        this.systemName = systemName;
    }

    public void collectData() {

    }

    public void analyzeData() {

    }

    @Override
    public String toString() {
        return "MonitoringSystem{" +
                "systemName='" + systemName + '\'' +
                '}';
    }
}
