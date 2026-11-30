public class Pikachu extends Pokemon {
    //atributy navic
    private int electric;

    //konstruktor
    public Pikachu(int electric, int hp, int attack, int defense)  {
        //vyuzijeme konstruktor predka
        super(hp, attack, defense);
        //kontrola nove vlastnosti
        if(electric < 0) {
            throw new IllegalArgumentException("Electric nesmi byt zaporna");
        }
        //electric je ok
        this.electric = electric;
        //kontrolni vypis
        System.out.println("Volim si tebe Pikachu");
    }

    //getter a setter na electric
    public int getElectric() {
        return electric;
    }

    public void setElectric(int electric) {
        if(electric >= 0) {
            //electric je ok -> zmenim ho
            this.electric = electric;
        }
    }

    //toString
    @Override
    public String toString() {
        //vyuzivame toString z Pokemon
        String vypis = "Pikachu - " + super.toString();
        if(getHp() > 0) {
            vypis += " / electric: " + getElectric();
        }
        //vratime vypis
        return vypis;
    }

    //spec. schopnosti
    public void spark(Pokemon enemy) {
        //kontrola
        if((getHp() > 0) && (enemy.getHp() > 0) && (!this.equals(enemy))) {
            //oba dva zijeme a neutocim sam na sebe
            //kontrola electric
            if(getElectric() >= 3) {
                //mam electric
                System.out.println(this + " zasahl jiskrou: " + enemy);
                //odectu electric
                setElectric(getElectric() - 3);
                //odectu nepriteli zivoty
                enemy.setHp(enemy.getHp() - 2);
            } else {
                //nemam electric -> nekouzlim
                System.out.println("Nedostatek electric");
            }
        } else {
            System.out.println("Nelze pouzit jiskru");
        }
    }

    public void electric_punch(Pokemon enemy) {
        //kontrola
        if((getHp() > 0) && (enemy.getHp() > 0) && (!this.equals(enemy))) {
            //oba dva ziji a neutocim sam na sebe -> pouzijeme el. pest
            //neni potreba kontrolovat electric
            System.out.println(this + " zasahl el. pesti: " + enemy);
            //odectu hp
            enemy.setHp(enemy.getHp() - getElectric());
            //nastavim svoji electric na 0
            setElectric(0);
        } else {
            System.out.println("Nelze pouzit el. pest");
        }
    }

    public void electric_insulation() {
        if(getHp() > 0) {
            //ziju -> test na electric
            if(getElectric() >= 5) {
                //ziju a mam electric
                System.out.println(this + " se izoloval");
                //odectu electric
                setElectric(getElectric() - 5);
                //zvysime defense var. A - pres des. cisla
                setDefense((int)(getDefense() * 1.25));
                //zvysime defense var. B - pres nasobeni a deleni
                //setDefense((getDefense() * 5) / 4);
            } else {
                //nemam electric
                System.out.println("Nedostatek electric");
            }
        } else {
            System.out.println("Nelze pouzit el. izolaci");
        }
    }
}
