package org.example;

public class Main {
    public static void main(String[] args) {

        String[] route15Stops = {"Центр", "ЖД вокзал", "Аеропорт"};

        TransportVehicle vehicle = new TransportVehicle("123", "Bus", 50, "15", "Active");
        Route route = new Route("15", "Центр", "Аеропорт", route15Stops);
        GpsTracker tracker = new GpsTracker("T001", 46.48, 30.73);
        Driver driver = new Driver("Іван Сідоров", 5);
        Dispatcher dispatcher = new Dispatcher("Олена Сідорова", "Night");
        BusStop stop = new BusStop("ЖД вокзал", "вул. Пушкінська");
        Passenger passenger = new Passenger("Артем", "15");
        MonitoringSystem system = new MonitoringSystem("CityMonitor");

        System.out.println(vehicle.toString());
        System.out.println(route.toString());
        System.out.println(tracker.toString());
        System.out.println(driver.toString());
        System.out.println(dispatcher.toString());
        System.out.println(stop.toString());
        System.out.println(passenger.toString());
        System.out.println(system.toString());

        // плюс приклад виклику методу з масивом
        route.printStops();
    }
}
