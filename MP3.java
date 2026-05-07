public class MP3 extends Gadget {
    private int memory;

    public MP3(String model, double price, int weight, String size, int memory) {
        super(model, price, weight, size);
        this.memory = memory;
    }

    public String downloadMusic(int size) {
        if (size > memory) {
            return "Not enough memory!";
        }
        memory -= size;
        return "Downloaded music of size " + size;
    }

    public String deleteMusic(int size) {
        memory += size;
        return "Deleted music of size " + size;
    }

    @Override
    public String display() {
        return super.display() + ", Memory: " + memory;
    }
}