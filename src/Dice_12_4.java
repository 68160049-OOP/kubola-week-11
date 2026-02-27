public class Dice_12_4 {
    private int value;
    public Dice_12_4() {
        roll(); // ทอยทันทีที่สร้างวัตถุ (Constructor)
    }

    public void roll() {
        value = (int)(Math.random() * 6) + 1;
    }

    public int getValue() {
        return value;
    }
}