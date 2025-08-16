package ru.netology.manager;

import ru.netology.domain.Ticket;

import java.util.Comparator;

public class TicketTimeComparator implements Comparator<Ticket> {

    @Override
    public int compare(Ticket t1, Ticket t2) {
        int d1 = durationMinutes(t1);
        int d2 = durationMinutes(t2);
        return Integer.compare(d1, d2);
    }

    private int durationMinutes(Ticket t) {
        int depH = t.getDepartureTime() / 100;
        int depM = t.getDepartureTime() % 100;
        int arrH = t.getArrivalTime() / 100;
        int arrM = t.getArrivalTime() % 100;

        return (arrH * 60 + arrM) - (depH * 60 + depM);
    }
}