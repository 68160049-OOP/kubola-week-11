public class Dice_12_2 {
    public int value;
    public void roll() {
        value = (int)(Math.random() * 6) + 1;
    }
}