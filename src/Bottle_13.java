public class Bottle_13 {
    private int capacity;
    private int waterVolume;

    public Bottle_13(int capacity, int waterVolume) {
        this.capacity = capacity;
        this.waterVolume = waterVolume;
    }

    public void filled() {
        waterVolume = capacity;
    }

    public void pourAll(Bottle_13 b) {
        b.addWaterVolume(waterVolume);
        waterVolume = 0;
    }

    public void pourAll() {
        waterVolume = 0;
    }

    private void addWaterVolume(int wv) {
        waterVolume = waterVolume + wv;
        if (waterVolume > capacity) waterVolume = capacity; // ป้องกันน้ำล้น
    }

    public void pourUntilFull(Bottle_13 b) {
        int spaceLeft = b.capacity - b.waterVolume;
        waterVolume = waterVolume - spaceLeft;
        b.waterVolume = b.capacity;
    }

    public void showInfo() {
        System.out.println("Bottle: " + capacity + " litre, Water volume: " + waterVolume + " litre.");
    }
}