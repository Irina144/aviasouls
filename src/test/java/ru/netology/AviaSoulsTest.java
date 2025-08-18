package ru.netology;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.domain.Ticket;
import ru.netology.manager.AviaSouls;
import ru.netology.manager.TicketTimeComparator;

import static org.junit.jupiter.api.Assertions.*;

public class AviaSoulsTest {

    private AviaSouls manager;
    private TicketTimeComparator timeComparator;

    private final Ticket t1 = new Ticket(1, 5000, "SVO", "LED", 900, 1030);   // 1ч30м
    private final Ticket t2 = new Ticket(2, 7000, "SVO", "LED", 950, 1200);   // 2ч10м
    private final Ticket t3 = new Ticket(3, 4000, "SVO", "LED", 600, 800);    // 2ч00м
    private final Ticket t4 = new Ticket(4, 6000, "SVO", "LED", 1400, 1530);  // 1ч30м
    private final Ticket t5 = new Ticket(5, 5500, "SVO", "KZN", 730, 930);    // др. направление
    private final Ticket t6 = new Ticket(6, 6500, "SVO", "LED", 1230, 1315);  // 0ч45м — самый быстрый

    @BeforeEach
    void setup() {
        manager = new AviaSouls();
        timeComparator = new TicketTimeComparator();

        manager.add(t1);
        manager.add(t2);
        manager.add(t3);
        manager.add(t4);
        manager.add(t5);
        manager.add(t6);
    }


    @Test
    void comparatorShouldReturnNegativeWhenFirstShorter() {
        assertTrue(timeComparator.compare(t1, t2) < 0, "t1 (90m) должен быть меньше t2 (130m)");
    }

    @Test
    void comparatorShouldReturnZeroWhenEqualDuration() {
        assertEquals(0, timeComparator.compare(t1, t4), "t1 и t4 оба по 90 минут");
    }

    @Test
    void comparatorShouldReturnPositiveWhenFirstLonger() {
        assertTrue(timeComparator.compare(t2, t6) > 0, "t2 (130m) должен быть больше t6 (45m)");
    }


    @Test
    void searchShouldSortByPriceAscending() {
        Ticket[] actual = manager.search("SVO", "LED");
        Ticket[] expected = new Ticket[] { t3, t1, t4, t6, t2 }; // 4000 < 5000 < 6000 < 6500 < 7000
        assertArrayEquals(expected, actual);
    }

    @Test
    void searchShouldReturnEmptyWhenNotFound() {
        Ticket[] actual = manager.search("LED", "KZN");
        assertEquals(0, actual.length);
    }


    @Test
    void searchAndSortByShouldSortByFlightTimeAscending() {
        Ticket[] actual = manager.searchAndSortBy("SVO", "LED", timeComparator);
        Ticket[] expected = new Ticket[] { t6, t1, t4, t3, t2 }; // 45m, 90m, 90m, 120m, 130m
        assertArrayEquals(expected, actual);
    }

    @Test
    void searchAndSortByShouldReturnEmptyWhenNotFound() {
        Ticket[] actual = manager.searchAndSortBy("KZN", "LED", timeComparator);
        assertEquals(0, actual.length);
    }

    @Test
    void compareToShouldCompareByPrice() {
        Ticket cheaper = new Ticket(10, 3000, "SVO", "LED", 900, 1000);
        Ticket expensive = new Ticket(11, 6000, "SVO", "LED", 900, 1000);

        assertTrue(cheaper.compareTo(expensive) < 0);
        assertTrue(expensive.compareTo(cheaper) > 0);
        assertEquals(0, cheaper.compareTo(new Ticket(12, 3000, "SVO", "LED", 900, 1000)));
    }
}
