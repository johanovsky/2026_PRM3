public class Arena {
    public static void main(String[] args) {
        Pikachu p1 = new Pikachu(15, 10, 12, 8);
        Pokemon p2 = new Pokemon(10, 10, 10);
        Pikachu p3 = new Pikachu(10, 10, 10, 10);
        
        //test jiskry
        p1.spark(p2);
        //kontrolni vypis
        System.out.println(p1);
        System.out.println(p2);
        //test sebeposkozovani
        p1.spark(p1);

        p1.spark(p3);
        System.out.println(p1);
        System.out.println(p3);

        //test el. pesti
        p1.electric_punch(p2);
        //kontrolni vypis
        System.out.println(p1);
        System.out.println(p2);

        //nabijeme nejakou electric
        p1.setElectric(5);
        p1.electric_punch(p3);
        //kontrolni vypis
        System.out.println(p1);
        System.out.println(p3);

        //test izolace
        p1.electric_insulation();
        p3.electric_insulation();
        System.out.println(p3);
        p3.electric_insulation();
        System.out.println(p3);
    }
}
