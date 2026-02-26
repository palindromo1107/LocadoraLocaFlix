package model;

public class Filme {

    private int id;
    private String nome;
    private String diretor;
    private String genero;
    private boolean disponivel;

    public Filme(){};

    public Filme(int id, String nome, String diretor, String genero, boolean disponivel) {
        this.id = id;
        this.nome = nome;
        this.diretor = diretor;
        this.genero = genero;
        this.disponivel = disponivel;
    }

    public String getDiretor() {
        return diretor;
    }

    public String getGenero() {
        return genero;
    }

    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }

    public boolean getDisponivel() {
        return disponivel;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setdisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

}