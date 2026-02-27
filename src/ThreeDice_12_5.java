public class ThreeDice_12_5 {
    private Dice_12_5 d1, d2, d3;

    public void play() {
        d1 = new Dice_12_5();
        d2 = new Dice_12_5();
        d3 = new Dice_12_5();
    }

    public void display() {
        int v1 = d1.getValue();
        int v2 = d2.getValue();
        int v3 = d3.getValue();

        System.out.println("Dice: " + v1 + " " + v2 + " " + v3);

        boolean isWin = (v1 == v2 && v2 == v3) ||
                (v1 % 2 != 0 && v2 % 2 != 0 && v3 % 2 != 0) ||
                (v1 % 2 == 0 && v2 % 2 == 0 && v3 % 2 == 0);

        System.out.println("Result: " + (isWin ? "Win" : "Lose"));
    }
}