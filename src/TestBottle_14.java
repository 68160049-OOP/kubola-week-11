public class TestBottle_14 {
    public static void main(String[] args) {

        Bottle_14 b1 = new Bottle_14(3, 0);
        Bottle_14 b2 = new Bottle_14(5, 0);

        System.out.println("---------- Start ----------");
        b1.showInfo();
        b2.showInfo();

        System.out.println("---- After fill bottle b2 (5L) ----");
        b1.showInfo();
        b2.showInfo();

        b2.pourUntilFull(b1);
        System.out.println("---- After pour bottle b2 to b1 until full ----");
        b1.showInfo();
        b2.showInfo();
    }
}