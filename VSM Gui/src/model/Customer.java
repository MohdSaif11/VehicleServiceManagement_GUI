package model;

public class Customer {
    private int id;
    private String name;
    private String phone;
    private String vehicle;
    private String service;

    public Customer(int id, String name, String phone, String vehicle, String service) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.vehicle = vehicle;
        this.service = service;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getVehicle() { return vehicle; }
    public String getService() { return service; }
}
