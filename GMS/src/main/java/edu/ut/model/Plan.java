package edu.ut.model;

public class Plan {
    private String id;
    private String name;
    private int durationInDays;
    private double price;

    public Plan(String id, String name, int durationInDays, double price) {
        this.id = id;
        this.name = name;
        this.durationInDays = durationInDays;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDurationInDays() {
        return durationInDays;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Gói tập {" +
                "ID='" + id + '\'' +
                ", Tên='" + name + '\'' +
                ", Thời hạn=" + durationInDays + " ngày" +
                ", Giá=" + price + " VND" +
                '}';
    }
}
