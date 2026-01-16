public class Armatura extends Oggetto{
    private int difesa;
    private String tipoDanno;

    Armatura(String nome, String categoria, String descrizione) {
        super(nome, categoria, descrizione);
    }

    //Getter e setter
    public int getDifesa() {
        return difesa;
    }
    public void setDifesa(int difesa) {
        this.difesa = difesa;
    }

    public String getTipoDanno() {
        return tipoDanno;
    }
    public void setTipoDanno(String tipoDanno) {
        this.tipoDanno = tipoDanno;
    }

    //TODO: danni fisici=taglio, perforazione, urto; danni magici=fuoco, ghiaccio, classico

    //Per ora armatura è intera --> separazione corpo - elmo
}