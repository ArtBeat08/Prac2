package org.example;

public class GpsTracker {
    public String trackerId;
    public double latitude;
    public double longitude;

    public GpsTracker(String trackerId, double latitude, double longitude) {
        this.trackerId = trackerId;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public void updateCoordinates(double newLatitude, double newLongitude) {
        latitude = newLatitude;
        longitude = newLongitude;
    }

    public void sendData() {
    }

    @Override
    public String toString() {
        return "GpsTracker{" +
                "trackerId='" + trackerId + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }
}
