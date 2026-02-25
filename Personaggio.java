public class Personaggio extends Entita{
    private  int lvl=0;
    private int mostriUccisi;
    private int totMostriUccisi=0;
    private String inventario[] = new String[5];

    Personaggio(String nome, int puntiVita, int forza, String razza){
        super(nome, puntiVita, forza, razza);
    }

    //Setter e getter
    public int getMostriUccisi() {
        return mostriUccisi;
    }
    public void setMostriUccisi(int mostriUccisiAdesso) {
        this.mostriUccisi += mostriUccisiAdesso;
    }

    public int getLvl() {
        return lvl;
    }
    public void setLvl(int lvl) {
        this.lvl = lvl;
    }

    public int getTotMostriUccisi() {
        return totMostriUccisi;
    }
    public void setTotMostriUccisi(int totMostriUccisi) {
        this.totMostriUccisi = totMostriUccisi;
    }

    public void getInventario() {
        for (int i = 0; i < inventario.length; i++){
            if (inventario[i]!=null) System.out.println(inventario[i]);
        }
    }
    public void setInventario(String inventario) {
        int c=0;
        for (int i = 0; i < this.inventario.length; i++){
            if (this.inventario[i]==null) {
                this.inventario[i]=inventario;
                c++;
            }
        }
        if (c==0) System.out.println("Il tuo inventario è pieno");;
    }

    //Metodi
    //Metodo per far alzare di livello il personaggio
    public void upLvl(){
        int c=0;
        //r - quanto aumentare in percentuale la formula per vedere quanti mostri uccidere per upLvL
        double r = 0.09 + (0.13 - 0.09) * Math.random();
        int mostriDaUccidere = (int) (10 * (Math.pow(1+r,lvl-10)));

        if (mostriUccisi==1 && lvl==0) c++; //Per il totorial || lvl 0 --> 1 mostro
        else if (mostriUccisi==5 && lvl<=7) c++; //lvl 1-7 --> 5 mostri
        else if (mostriUccisi==10 && lvl<=10) c++; //lvl 7-10 --> 10 mostri
        else if (mostriUccisi >= mostriDaUccidere) c++;

        totMostriUccisi+=mostriUccisi;
        if (c!=0) {
            lvl++;
            mostriUccisi=0;
        }
    }
    public void attaccaMostro(String mostro){
        int danno=attacca();
        System.out.println(nome + " attacca il " + mostro + " con un danno di: " + danno);
    }
}