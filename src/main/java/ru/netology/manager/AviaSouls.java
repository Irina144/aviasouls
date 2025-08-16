package ru.netology.manager;

import ru.netology.domain.Ticket;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AviaSouls {
    private final List<Ticket> tickets = new ArrayList<>();

    public void add(Ticket ticket) {
        tickets.add(ticket);
    }

    public Ticket[] search(String from, String to) {
        return tickets.stream()
                .filter(t -> t.getFrom().equals(from) && t.getTo().equals(to))
                .sorted() // Comparable<Ticket> — по цене
                .toArray(Ticket[]::new);
    }

    public Ticket[] searchAndSortBy(String from, String to, Comparator<Ticket> comparator) {
        return tickets.stream()
                .filter(t -> t.getFrom().equals(from) && t.getTo().equals(to))
                .sorted(comparator)
                .toArray(Ticket[]::new);
    }
}