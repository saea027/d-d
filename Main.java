//TODO: fare una classe inventario: (SARA)
// (
//    + funzionalità di raccolota oggetti dal mostro (in modo randomico)
//    + metodo di trovare oggetti/matoriali a terra
// )

//TODO: Gestione battaglia (GIROLDI)

//TODO: COMMENTI PER SPIEGAZIONE (Anche alla fine spiegare tutto)

//TODO: Si può fare che dopo tot livelli fatti i mostri aumentano come categoria (new type mostri) (SARA)

import java.util.Scanner;

public class Main {
    static Scanner in = new Scanner(System.in);
    static Mostri m;
    static Personaggio p;

    public static void main(String[] args) {
        createPers();
        createMostri();

        //Per dare un'arma al personaggio all'inizio (Con il 20% di possibilità di ritrovo)
        //TODO: Mettere un danno all'arma di base in questione (GIROLDI)
        Arma a = new Arma("", "", "");
        boolean armaBase = a.trovaArma();
        if (armaBase==true) {
            p.setInventario("Spada");
            a.setNome("Spada");
            a.setCategoria("Taglio");
        }
    }

    public static void createPers(){
        int forza=0, pv=0, x=0;
        String razza;

        System.out.print("Nome del personaggio: ");
        String nome=in.nextLine();

        //Tutte le razze possibili che il giocatore può assumere
        String razzePos[] = new  String[]
                {"Umano", "Elfo", "Nano", "Vampiro", "Dragonoide", "Goblin"};
        do { //Per verificare se ha scritto una razza accettabile
            System.out.println("\n-----Tipi di razze possibili-----");
            for (int i=0; i< razzePos.length;i++) System.out.println(razzePos[i]);
            System.out.print("\nRazza del personaggio scelta: ");
            razza=in.nextLine();
            for (int i=0;i<razzePos.length;i++){
                if (razza.equals(razzePos[i])) {
                    x++;
                }
            }
        }while (x==0);
        if (razza.equals("Umano")){
            forza = 20;
            pv=100;
        }
        if (razza.equals("Elfo")){
            forza = 25;
            pv=90;
        }if (razza.equals("Nano")){
            forza = 35;
            pv=70;
        }if (razza.equals("Vampiro")){
            forza = 15;
            pv=110;
        }if (razza.equals("Dragonoide")){
            forza = 10;
            pv=120;
        }if (razza.equals("Goblin")){
            forza = 30;
            pv=80;
        }

        p = new Personaggio(nome, pv, forza, razza);
    }

    public static void createMostri(){
        int scelta = (int) (Math.random() * 3);
        int pv=0, forza=0;
        String nome="", razza="";
        switch (scelta){ //Mostri a livello 1 del giocatore,
            case 0:
                nome="Zombie";
                forza=10;
                razza="Non morto";
                pv=150;
                break;
            case 1:
                nome="Scheletro";
                forza=10;
                razza="Non morto";
                pv=80;
                break;
            case 2:
                nome="Stregone";
                forza=15;
                razza="Umano";
                pv=100;
                break;
        }
        m = new Mostri(nome,pv,forza,razza);
        m.molLvl(p.getLvl());
    }
}