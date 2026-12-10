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
    }
}
