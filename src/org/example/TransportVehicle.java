package org.example;

public class TransportVehicle {
    public String number;
    public String type;
    public int capacity;
    public String routeNumber;
    public String status;

    public TransportVehicle(String number, String type, int capacity, String routeNumber, String status) {
        this.number = number;
        this.type = type;
        this.capacity = capacity;
        this.routeNumber = routeNumber;
        this.status = status;
    }

    public void startRoute() {
    }

    public void stopRoute() {
    }

    public void changeStatus(String newStatus) {
        status = newStatus;
    }

    @Override
    public String toString() {
        return "TransportVehicle{" +
                "number='" + number + '\'' +
                ", type='" + type + '\'' +
                ", capacity=" + capacity +
                ", routeNumber='" + routeNumber + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
