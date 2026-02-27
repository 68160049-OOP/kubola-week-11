public class TestBottle_15 {
    public static void main(String[] args) {
        Bottle_15 b1 = new Bottle_15(3, 0);
        Bottle_15 b2 = new Bottle_15(5, 0);

        System.out.println("---------- Start (Problem 15) ----------");
        b1.showInfo(); b2.showInfo();

        b1.filled();
        System.out.println("---- After fill bottle b1 (3L) ----");
        b1.showInfo(); b2.showInfo();

        b1.pourAll(b2);
        System.out.println("---- After pour bottle b1 all into b2 ----");
        b1.showInfo(); b2.showInfo();

        b1.filled();
        System.out.println("---- After fill bottle b1 again ----");
        b1.showInfo(); b2.showInfo();

        b1.pourUntilFull(b2);
        System.out.println("---- After pour bottle b1 to b2 until full ----");
        b1.showInfo(); b2.showInfo();
    }
}