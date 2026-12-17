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

/*
    public void boost(Pikachu friend) {
        //var A] - instanceof
        if(friend instanceof Raichu) {
            System.out.println("Nelze boostit Raichu");
        } else {
            //kontrola jestli zijeme
            if((getHp() > 0) && (friend.getHp() > 0)) {
                //oba zijeme
                if(getElectric() >= 10)  {
                    //mam manu
                    System.out.println(this + " naboostil : " + friend);
                    setElectric(getElectric() - 10);
                    friend.setAttack(friend.getAttack() + 2);
                    friend.setDefense(friend.getDefense() + 2);
                } else {
                    //nemam manu
                    System.out.println("Nedostatek electric");
                }
            } else {
                //alespoj jeden je mrtvy
                System.out.println("Nelze pouzit boost");
            }
        }
    }
*/
/*
    public void boost(Pikachu friend) {
        //var b] - getSimpleName
        if(friend.getClass().getSimpleName().equals("Pikachu")) {
            //pokud to spadlo sem, tak opravdu je pikachu
            //kontrola jestli zijeme
            if((getHp() > 0) && (friend.getHp() > 0)) {
                //oba zijeme
                if(getElectric() >= 10)  {
                    //mam manu
                    System.out.println(this + " naboostil : " + friend);
                    setElectric(getElectric() - 10);
                    friend.setAttack(friend.getAttack() + 2);
                    friend.setDefense(friend.getDefense() + 2);
                } else {
                    //nemam manu
                    System.out.println("Nedostatek electric");
                }
            } else {
                //alespoj jeden je mrtvy
                System.out.println("Nelze pouzit boost");
            }
        } else {
            System.out.println("Nelze boostit Raichu");
        }
    }
*/
    public void boost(Pikachu friend) {
        //var c] - getClass
        if(friend.getClass().equals(Pikachu.class)) {
            //pokud to spadlo sem, tak opravdu je pikachu
            //kontrola jestli zijeme
            if((getHp() > 0) && (friend.getHp() > 0)) {
                //oba zijeme
                if(getElectric() >= 10)  {
                    //mam manu
                    System.out.println(this + " naboostil : " + friend);
                    setElectric(getElectric() - 10);
                    friend.setAttack(friend.getAttack() + 2);
                    friend.setDefense(friend.getDefense() + 2);
                } else {
                    //nemam manu
                    System.out.println("Nedostatek electric");
                }
            } else {
                //alespoj jeden je mrtvy
                System.out.println("Nelze pouzit boost");
            }
        } else {
            System.out.println("Nelze boostit Raichu");
        }
    }
}
