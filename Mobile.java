public class Mobile extends Gadget {
    private int credit;

    public Mobile(String model, double price, int weight, String size, int credit) {
        super(model, price, weight, size);
        this.credit = credit;
    }

    public void addCredit(int amount) {
        credit += amount;
    }

    public String makeCall(String number, int duration) {
        if (credit <= 0) {
            return "Not enough credit!";
        }
        credit -= duration;
        return "Calling " + number + " for " + duration + " minutes.";
    }

    @Override
    public String display() {
        return super.display() + ", Credit: " + credit;
    }
}