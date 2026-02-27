public class TestBottle_13 {
    public static void main(String[] args) {

        Bottle_13 b1 = new Bottle_13(3, 0);
        Bottle_13 b2 = new Bottle_13(5, 0);

        System.out.println("---------- Start ----------");
        b1.showInfo();
        b2.showInfo();

        b1.filled();
        System.out.println("---- After fill bottle b1 ----");
        b1.showInfo();
        b2.showInfo();

        b1.pourAll(b2);
        System.out.println("---- After pour bottle b1 to b2 ----");
        b1.showInfo();
        b2.showInfo();

        b1.filled();
        System.out.println("---- After fill bottle b1 ----");
        b1.showInfo();
        b2.showInfo();

        b1.pourUntilFull(b2);
        System.out.println("---- After pour bottle b1 to b2 (until full) ----");
        b1.showInfo();
        b2.showInfo();

        b2.pourAll();
        System.out.println("---- After pour bottle b2 ----");
        b1.showInfo();
        b2.showInfo();

        b1.pourAll(b2);
        System.out.println("---- After pour bottle b1 to b2 ----");
        b1.showInfo();
        b2.showInfo();

        b1.filled();
        System.out.println("---- After fill bottle b1 ----");
        b1.showInfo();
        b2.showInfo();

        b1.pourAll(b2);
        System.out.println("---- After pour bottle b1 to b2 ----");
        b1.showInfo();
        b2.showInfo();
    }
}