package ru.netology.domain;

public class Ticket implements Comparable<Ticket> {
    private final int id;
    private final int price;
    private final String from;
    private final String to;

    private final int departureTime;
    private final int arrivalTime;

    public Ticket(int id, int price, String from, String to, int departureTime, int arrivalTime) {
        this.id = id;
        this.price = price;
        this.from = from;
        this.to = to;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    public int getId() { return id; }
    public int getPrice() { return price; }
    public String getFrom() { return from; }
    public String getTo() { return to; }
    public int getDepartureTime() { return departureTime; }
    public int getArrivalTime() { return arrivalTime; }

    @Override
    public int compareTo(Ticket other) {

        return Integer.compare(this.price, other.price);
    }
}