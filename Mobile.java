public class Mobile extends Gadget {
    private int credit;

    public Mobile(String model, double price, int weight, String size, int credit) {
        super(model, price, weight, size);
        this.credit = credit;
    }

    public int getCredit() {
        return credit;
    }

    public void addCredit(int amount) {
        if (amount > 0) {
            credit += amount;
            System.out.println("Credit added. New credit: " + credit);
        } else {
            System.out.println("Enter positive amount.");
        }
    }

    public void makeCall(String phoneNumber, int duration) {
        if (credit >= duration) {
            credit -= duration;
            System.out.println("Calling " + phoneNumber + " for " + duration + " minutes.");
            System.out.println("Remaining credit: " + credit);
        } else {
            System.out.println("Not enough credit.");
        }
    }

    public void display() {
        super.display();
        System.out.println("Credit: " + credit);
    }
}
