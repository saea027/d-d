public class Oggetto {
    private String nome;
    private String categoria;
    private String descrizione;

    //Costruttore
    Oggetto(String nome, String categoria, String descrizione){
        this.nome=nome;
        this.categoria=categoria;
        this.descrizione=descrizione;
    }

    //Getter e setter
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescrizione() {
        return descrizione;
    }
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }
}