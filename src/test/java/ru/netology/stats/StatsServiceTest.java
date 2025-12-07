package ru.netology.stats;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StatsServiceTest {

    long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    public void shouldCalculateSum() {
        StatsService service = new StatsService();
        long expected = 8 + 15 + 13 + 15 + 17 + 20 + 19 + 20 + 7 + 14 + 14 + 18;
        long actual = service.sumSales(sales);
        assertEquals(expected, actual);
    }

    @Test
    public void shouldCalculateAverage() {
        StatsService service = new StatsService();
        long expected = (8 + 15 + 13 + 15 + 17 + 20 + 19 + 20 + 7 + 14 + 14 + 18) / 12;
        long actual = service.averageSales(sales);
        assertEquals(expected, actual);
    }

    @Test
    public void shouldFindMaxSalesMonth() {
        StatsService service = new StatsService();
        int expected = 8; // последний месяц с продажами 20 (8-й месяц в массиве)
        int actual = service.maxSalesMonth(sales);
        assertEquals(expected, actual);
    }

    @Test
    public void shouldFindMinSalesMonth() {
        StatsService service = new StatsService();
        int expected = 9; // месяц с продажами 7 (9-й месяц в массиве)
        int actual = service.minSales(sales);
        assertEquals(expected, actual);
    }

    @Test
    public void shouldCountMonthsBelowAverage() {
        StatsService service = new StatsService();
        int expected = 5; // месяцы с продажами ниже среднего (15)
        int actual = service.monthsBelowAverage(sales);
        assertEquals(expected, actual);
    }

    @Test
    public void shouldCountMonthsAboveAverage() {
        StatsService service = new StatsService();
        int expected = 5; // месяцы с продажами выше среднего (15)
        int actual = service.monthsAboveAverage(sales);
        assertEquals(expected, actual);
    }

    @Test
    public void shouldHandleEmptyArray() {
        StatsService service = new StatsService();
        long[] emptySales = {};

        assertEquals(0, service.sumSales(emptySales));
        assertEquals(0, service.averageSales(emptySales));
        assertEquals(0, service.monthsBelowAverage(emptySales));
        assertEquals(0, service.monthsAboveAverage(emptySales));
    }

    @Test
    public void shouldHandleSingleElement() {
        StatsService service = new StatsService();
        long[] singleSale = {100};

        assertEquals(100, service.sumSales(singleSale));
        assertEquals(100, service.averageSales(singleSale));
        assertEquals(1, service.maxSalesMonth(singleSale));
        assertEquals(1, service.minSales(singleSale));
        assertEquals(0, service.monthsBelowAverage(singleSale));
        assertEquals(0, service.monthsAboveAverage(singleSale));
    }
}