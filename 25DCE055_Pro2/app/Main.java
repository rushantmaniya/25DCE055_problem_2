import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        DaySales daySales = new DaySales();
        Counter[] counters = {
            new DineInCounter(new String[] {"Pizza", "Soup", "Sushi", "Pasta"}, daySales),
            new OnlineCounter(new String[] {"Soup", "Pasta", "Burger", "Pizza"}, daySales)
        };
        Thread[] threads = new Thread[counters.length];

        for (int index = 0; index < counters.length; index++) {
            threads[index] = new Thread(counters[index], counters[index].getName());
            threads[index].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        int totalRejected = 0;
        System.out.println("*** Day Summary ***");
        for (Counter counter : counters) {
            System.out.println(counter.getName() + ": " + counter.getBills() + " bill(s), "
                    + counter.getRejected() + " rejected, Rs. " + counter.getAmount());
            totalRejected += counter.getRejected();
        }
        System.out.println("Total bills: " + daySales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + daySales.getTotal());
    }
}