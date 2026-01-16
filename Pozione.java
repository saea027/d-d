public class Pozione extends Oggetto{
    private int puntiVita;

    Pozione (String nome, String categoria, String descrizione) {super(nome, categoria, descrizione);}

    //Getter e setter
    public int getPuntiVita() {
        return puntiVita;
    }
    public void setPuntiVita(int puntiVita) {
        this.puntiVita = puntiVita;
    }

    //Pozioni di forza e di cura
}