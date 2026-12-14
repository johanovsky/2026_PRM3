public class Raichu extends Pikachu {
    
    //atributy
    //var. a] staticka inicializace
    private int ultimateCounter = 1;

    //konstruktor
    public Raichu(int electric, int hp, int attack, int defense) {
        //vyuzit konstruktor predka
        super(electric, hp, attack, defense);
        //var . b] nastavime pocitadlo ultimatek v konstruktoru
        //ultimateCounter = 1;
        //opravny vypis
        System.out.println("Teda vlastne tebe Raichu");
    }

    //getter na ultimateCounter
    public int getUltimateCounter() {
        return  ultimateCounter;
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

    public void thunder_shield() {
        //kontrola
        if(getHp() > 0) {
            //kontrola many
            if(getElectric() >= 5) {
                //ziju a mam manu
                System.out.println(this + " pouzil hromovy stit");
                setDefense(getDefense() + 3);
                setElectric(getElectric() - 5);
            } else {
                System.out.println("Nedostatek electric");
            }
        } else {
            System.out.println("Nelze pouzit hromovy stit");
        }
    }

    public void thunder_storm(Pokemon enemy) {
        //kontrola
        if((getHp() > 0) && (enemy.getHp() > 0) && (!this.equals(enemy))) {
            if((getElectric() >= 25) && (getUltimateCounter() > 0)) {
                //lze pouzit
                System.out.println(this + " zasahl hrom. bouri: " + enemy);
                //snizim electric
                setElectric(getElectric() - 25);
                //snizime pocitadlo ult
                ultimateCounter--;
                //nastavime hp
                enemy.setHp(1);
            } else {
                System.out.println("Nedostatek electric, nebo jiz pouzito");
            }
        } else {
            System.out.println("Nelze pouzit hromovou bouri");
        }
    }

}
