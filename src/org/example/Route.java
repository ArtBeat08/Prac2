package org.example;

public class Route {
    public String routeNumber;
    public String startPoint;
    public String endPoint;
    public String[] stops;

    public Route(String routeNumber, String startPoint, String endPoint, String[] stops) {
        this.routeNumber = routeNumber;
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.stops = stops;
    }

    public void printStops() {
        System.out.println("Stops for route " + routeNumber + ":");
        for (int i = 0; i < stops.length; i++) {
            System.out.println((i + 1) + ". " + stops[i]);
        }
    }
    public void changeEndPoint(String newEndPoint) {
        endPoint = newEndPoint;
    }

    @Override
    public String toString() {
        return "Route{" +
                "routeNumber='" + routeNumber + '\'' +
                ", startPoint='" + startPoint + '\'' +
                ", endPoint='" + endPoint + '\'' +
                ", stopsCount=" + stops.length +
                '}';
    }
}
