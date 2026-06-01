package model;

public class Disciplina {

    private int idDis;
    private String codDis;
    private String nome;

    public Disciplina(int idDis, String codDis, String nome) {
        this.idDis = idDis;
        this.codDis = codDis;
        this.nome = nome;
    }

    public int getIdDis() {
        return idDis;
    }

    public String getCodDis() {
        return codDis;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Disciplina{" +
                "idDis=" + idDis +
                ", codDis='" + codDis + '\'' +
                ", nome='" + nome + '\'' +
                '}';
    }
}