public class Entita {
    public String nome;
    public int puntiVita;
    public int forza;
    public String razza;

    //Costruttore
    public Entita(String nome, int vita, int forza, String razza){
        this.nome=nome;
        puntiVita=vita;
        this.forza=forza;
        this.razza=razza;
    }

    //Getter and Setter
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPuntiVita() {
        return puntiVita;
    }
    public void setPuntiVita(int puntiVita) {
        this.puntiVita = puntiVita;
    }

    public int getForza() {
        return forza;
    }
    public void setForza(int forza) {
        this.forza = forza;
    }

    //Metodi
    public boolean isVivo(){
        boolean vivo;
        if (puntiVita>0) vivo=true;
        else vivo=false;
        return vivo;
    }

    public int subDanni(int danno){
        if (danno==0) System.out.println(nome + " ha schivato il colpo");
        else if (puntiVita-danno>0) System.out.println(nome + " ha subito " + danno + " di danno, vita rimanente: " + (puntiVita-danno));
        else if (puntiVita-danno<0) System.out.println(nome + " è stato sconfitto");
        puntiVita-=danno;
        return puntiVita;
    }

    public int attacca(){ //DA NON TOCCARE, E' PERFETTO COSI'
        double mol = Math.floor(Math.random()*20)/10;
        int danno;
        double calcD=0;
        if (mol>0.5)  calcD= mol*forza;
        danno = (int) calcD;
        return danno;
    }
}