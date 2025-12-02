package org.example;

public class Dispatcher {
    public String name;
    public String shift;

    public Dispatcher(String name, String shift) {
        this.name = name;
        this.shift = shift;
    }

    public void monitorTransport() {
    }

    public void sendCommand(String commandText) {
    }

    @Override
    public String toString() {
        return "Dispatcher{" +
                "name='" + name + '\'' +
                ", shift='" + shift + '\'' +
                '}';
    }
}
