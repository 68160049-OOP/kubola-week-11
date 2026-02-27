public class TestThreeDice_12_4 {
    public static void main(String[] args) {
        Dice_12_4 d1 = new Dice_12_4();
        Dice_12_4 d2 = new Dice_12_4();
        Dice_12_4 d3 = new Dice_12_4();

        ThreeDice_12_4 myGame = new ThreeDice_12_4();
        myGame.checkResult(d1, d2, d3);
    }
}