public class Arma extends Oggetto{
    private int danno;
    private String tipoDanno;

    Arma(String nome, String categoria, String descrizione){
        super(nome, categoria, descrizione);
    }

    //Getter e setter
    public int getDanno() {
        return danno;
    }
    public void setDanno(int danno) {
        this.danno = danno;
    }

    public String getTipoDanno() {
        return tipoDanno;
    }
    public void setTipoDanno(String tipoDanno) {
        this.tipoDanno = tipoDanno;
    }

    //Metodi
    public boolean trovaArma(){
        boolean armaRicevuta=false;
        //Hai un 10% di possibilità di trovare la spada base all'inizio
        if (Math.random() < 0.20){
            armaRicevuta=true;
        }
        return armaRicevuta;
    }
    //TODO: settare tutte le armi base (non magiche) con i suoi danni base (GIROLDI)

    //TODO:Per avere armi magiche devi avere un tot lvl e le devi trovarle o modificarle --> più avanti farle modificare
    //TODO:Le armi fisiche sono casuali (il tipo di materiale) --> più avanti

    //CONCEPT SCUDO = 20% di parare l'attacco SE FISICO avversario, può attaccare per urto e se gli viene dato un certo materiale può parare anche gli attacchi magici
    //TODO: Lo scudo con un certo incantesimo può ritornare una tot di danno ricevuto --> più avant

    //ogni arma ha 1 attacco (2 se incantata) e si può scegliere quale.
    //questo a tutto tranne le armi di solo magia e l'arco
    //SE NON C'E' ASSOLUTAMENTE NIENTE DA FARE: farei 2 tipi di attacco per arma anche se non incantate (spada = attacco normale + stoccata (fa danni per perforazione), arco = attacco normale più urto (fa danno per urto) e così via

    //darei dei malus in base al danno (taglio=lacerazione (perdi 2 hp ogni turno), perforazione (-1hp ogni turno + debolezza), urto (mano danni), fuoco (come taglio), ghiaccio (come urto), classico (non so))
    //spada, falce = taglio (incantabile)
    //mazza, scudo = urto (incantabile)
    //arco, lancia = perforazione (incantabile)
    //staffa, bacchetta = solo magia

}