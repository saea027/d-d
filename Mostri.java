import java.util.Random;

public class Mostri extends Entita {
    private int lvl=0;
    public Mostri(String nome, int vita, int forza, String razza) {
        super(nome, vita, forza, razza);
    }

    //Setter e getter
    public int getLvl() {
        return lvl;
    }
    public void setLvl(int lvl) {
        this.lvl = lvl;
    }

    //Metodi
    public void attaccaPers(String pers){
        int danno=attacca();
        System.out.println(nome + "(" + razza + "), attacca" + pers + " con un danno di: " + danno);
    }

    public int molLvl(int lvlGioc){
        int mlvl= lvlGioc + (new Random().nextInt(4) - 2);
        if (mlvl<0) mlvl = 0;
        return mlvl;
    }
}