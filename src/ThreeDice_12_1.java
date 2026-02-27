public class ThreeDice_12_1 {
    public static void main(String[] args) {
        int d1 = (int)(Math.random() * 6) + 1;
        int d2 = (int)(Math.random() * 6) + 1;
        int d3 = (int)(Math.random() * 6) + 1;

        System.out.println("Dice 1: " + d1 + ", Dice 2: " + d2 + ", Dice 3: " + d3);

        if ((d1 == d2 && d2 == d3) ||
                (d1 % 2 != 0 && d2 % 2 != 0 && d3 % 2 != 0) ||
                (d1 % 2 == 0 && d2 % 2 == 0 && d3 % 2 == 0)) {
            System.out.println("Result: You Win!");
        } else {
            System.out.println("Result: You Lose!");
        }
    }
}