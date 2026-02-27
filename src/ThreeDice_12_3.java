public class ThreeDice_12_3{
    public static void main(String[] args) {
        // 1. สร้างวัตถุ
        Dice_12_3 d1 = new Dice_12_3();
        Dice_12_3 d2 = new Dice_12_3();
        Dice_12_3 d3 = new Dice_12_3();

        d1.roll();
        d2.roll();
        d3.roll();

        System.out.println("Dice: " + d1.getValue() + " " + d2.getValue() + " " + d3.getValue());

        if ((d1.getValue() == d2.getValue() && d2.getValue() == d3.getValue()) ||
                (d1.getValue() % 2 != 0 && d2.getValue() % 2 != 0 && d3.getValue() % 2 != 0) ||
                (d1.getValue() % 2 == 0 && d2.getValue() % 2 == 0 && d3.getValue() % 2 == 0)) {

            System.out.println("Result: Win");
        } else {
            System.out.println("Result: Lose");
        }
    }
}