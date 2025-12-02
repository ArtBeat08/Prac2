package org.example;

public class BusStop {
    public String stopName;
    public String location;

    public BusStop(String stopName, String location) {
        this.stopName = stopName;
        this.location = location;
    }

    public void showArrivalTime() {
    }

    @Override
    public String toString() {
        return "BusStop{" +
                "stopName='" + stopName + '\'' +
                ", location='" + location + '\'' +
                '}';
    }
}
