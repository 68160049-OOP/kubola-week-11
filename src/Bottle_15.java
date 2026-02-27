public class Bottle_15 {
    int capacity;
    int waterVolume;

    public Bottle_15(int capacity, int waterVolume) {
        this.capacity = capacity;
        this.waterVolume = waterVolume;
    }

    public void filled() {
        waterVolume = capacity;
    }

    public void pourAll(Bottle_15 b) {
        b.addWaterVolume(waterVolume);
        waterVolume = 0;
    }

    public void pourAll() {
        waterVolume = 0;
    }

    private void addWaterVolume(int wv) {
        waterVolume = waterVolume + wv;
    }

    public void pourUntilFull(Bottle_15 b) {
        int spaceLeft = b.capacity - b.waterVolume;
        waterVolume = waterVolume - spaceLeft;
        b.waterVolume = b.capacity;
    }

    public void showInfo() {
        System.out.println("Bottle: " + capacity + " litre, Water volume: " + waterVolume + " litre.");
    }
}