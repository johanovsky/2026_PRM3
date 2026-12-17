public class Arena2 {
    public static void main(String[] args) {
        Raichu r1 = new Raichu(10, 10, 10, 10);
        Pokemon p1 = new Pokemon(10, 10, 10);

        //test jiskry
        r1.spark(p1);
        System.out.println(r1);
        System.out.println(p1);

        //test el. pesti
        r1.electric_punch(p1);
        System.out.println(r1);
        System.out.println(p1);

        //test izolace
        //dobiti electric
        r1.setElectric(15);
        r1.electric_insulation();
        System.out.println(r1);

        //test hromoveho stitu
        r1.thunder_shield();
        System.out.println(r1);

        //test hromove boure
        p1.setHp(10);
        r1.setElectric(25);
        r1.thunder_storm(p1);
        System.out.println(r1);
        System.out.println(p1);
        r1.thunder_storm(p1);

        //test boost
        Pikachu p2 = new Pikachu(10, 10, 10, 10);
        System.out.println(r1);
        r1.setElectric(20);
        System.out.println(p2);
        r1.boost(p2);
        System.out.println("Po boost");
        System.out.println(r1);
        System.out.println(p2);
        r1.boost(r1);
        System.out.println(r1);
    }
}
