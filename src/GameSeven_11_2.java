public class GameSeven_11_2  {
    public static void main(String[] args) {
        Dice_11_2 d1,d2;
        int total;

        d1 = new Dice_11_2();
        d2 = new Dice_11_2();

        d1.score = (int)(Math.random() * 6) + 1;
        d2.score = (int)(Math.random() * 6) + 1;

        System.out.println(d1.score + " " + d2.score);

        total = d1.score + d2.score;

        if (total == 7)
            System.out.println("You win.");
        else
            System.out.println("You lose.");
    }
}
