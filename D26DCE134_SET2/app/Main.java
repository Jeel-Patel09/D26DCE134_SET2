package kitchen.app;
import kitchen.model.*;
public class Main {
    public static void main(String[] args) {
        DaySales sales = new DaySales();
        String[] dineItems = {
            "Pizza", "Soup", "Sushi", "Pasta"
        };

        String[] onlineItems = {
            "Soup", "Pasta", "Burger", "Pizza"
        };

        Counter[] counters = {
            new DineInCounter(dineItems, sales),
            new OnlineCounter(onlineItems, sales)
        };

        Thread[] threads = new Thread[counters.length];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }
        try {
            for (int i = 0; i < threads.length; i++) {
                threads[i].join();
            }
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        int totalRejected = 0;
        System.out.println("\n----- BILLING SUMMARY -----");
        for (Counter c : counters) {
            System.out.println(
                c.getName()
                + " : Bills = " + c.getBills()
                + ", Rejected = " + c.getRejected()
                + ", Amount = Rs. " + c.getAmount()
            );
            totalRejected += c.getRejected();
        }

        System.out.println("Total Bills = " + sales.getBillCount());

        System.out.println("Total Rejected = " + totalRejected);

        System.out.println("Day Total = Rs. " + sales.getTotal());
    }
}
