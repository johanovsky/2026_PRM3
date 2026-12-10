public class Raichu extends Pikachu {
    
    //konstruktor
    public Raichu(int electric, int hp, int attack, int defense) {
        //vyuzit konstruktor predka
        super(electric, hp, attack, defense);
        //opravny vypis
        System.out.println("Teda vlastne tebe Raichu");
    }

    //Prepsani metod od predka
    @Override 
    public void spark(Pokemon enemy) {
        //kontrola
        if((getHp() > 0) && (enemy.getHp() > 0) && (!this.equals(enemy))) {
            //oba ziji a neutocim sam na sebe
            //kontrola many
            if(getElectric() >= 2) {
                //mam manu
                //vypis
                System.out.println(this + " zasahl jiskrou: " + enemy);
                setElectric(getElectric() - 2);
                enemy.setHp(enemy.getHp() - 3);
            } else {
                //nemam manu
                System.out.println("Nedostatek electric");
            }
        } else {
            //minimalne jeden nezije, nebo utocim sam na sebe
            System.out.println("Nelze pouzit jiskru");
        }
    }

    @Override
    public void electric_punch(Pokemon enemy) {
        //kontrola
        if((getHp() > 0) && (enemy.getHp() > 0) && (!this.equals(enemy))) {
            //oba dva zijeme a neutocim sam na sebe
            System.out.println(this + " zasahl el. pesti: " + enemy);
            //poskozeni
            enemy.setHp(enemy.getHp() - getElectric());
            //snizime electric
            setElectric(getElectric() / 2);
        } else {
            //minimalne jeden nezije, nebo utocim sam na sebe
            System.out.println("Nelze pouzit el. pest");
        }
    }

    @Override
    public void electric_insulation() {
        //kontrola
        if(getHp() > 0) {
            //ziju a mohu izolovat
            //kontrola electric
            if(getElectric() >= 6) {
                //mam electric
                System.out.println(this + " izolovan");
                setElectric(getElectric() - 6);
                setDefense((int)(getDefense() * 1.5));
            } else {
                //nemam electric
                System.out.println("Nedostatek electric");
            }
        } else {
            //mrtvola neizoluje
            System.out.println("Nelze pouzit izolaci");
        }
    }

}
