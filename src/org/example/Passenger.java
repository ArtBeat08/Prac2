package org.example;

public class Passenger {
    public String name;
    public String favoriteRoute;

    public Passenger(String name, String favoriteRoute) {
        this.name = name;
        this.favoriteRoute = favoriteRoute;
    }

    public void checkTransport() {
    }

    @Override
    public String toString() {
        return "Passenger{" +
                "name='" + name + '\'' +
                ", favoriteRoute='" + favoriteRoute + '\'' +
                '}';
    }
}
