package org.lab6;
public class Ticket {
    private int id;
    private String event;
    private double price;

    public Ticket(int id, String event, double price) {
        this.id = id;
        this.event = event;
        this.price = price;
    }
    public int getId() {
        return id;
    }
    public String getEvent() {
        return event;
    }
    public double getPrice() {
        return price;
    }
    @Override
    public String toString() {
        return "Ticket{id=" + id +
                ", event='" + event + '\'' +
                ", price=" + price + "}";
    }
}
