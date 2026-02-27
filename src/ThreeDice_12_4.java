public class ThreeDice_12_4 {
    public void checkResult(Dice_12_4 d1, Dice_12_4 d2, Dice_12_4 d3) {
        int v1 = d1.getValue();
        int v2 = d2.getValue();
        int v3 = d3.getValue();

        System.out.println("Dice: " + v1 + " " + v2 + " " + v3);

        boolean isWin = (v1 == v2 && v2 == v3) ||
                (v1 % 2 != 0 && v2 % 2 != 0 && v3 % 2 != 0) ||
                (v1 % 2 == 0 && v2 % 2 == 0 && v3 % 2 == 0);

        if (isWin) {
            System.out.println("Result: Win");
        } else {
            System.out.println("Result: Lose");
        }
    }
}