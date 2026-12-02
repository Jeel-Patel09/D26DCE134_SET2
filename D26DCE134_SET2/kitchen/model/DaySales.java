package kitchen.model;
public class DaySales {

    private int billCount = 0;
    private int total = 0;
    public synchronized int issueBill(int amount) {
        billCount++;
        total += amount;
        return billCount;
    }

    public synchronized int getBillCount() {
        return billCount;
    }

    public synchronized int getTotal() {
        return total;
    }
}
