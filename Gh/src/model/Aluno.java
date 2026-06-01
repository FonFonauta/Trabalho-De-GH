package model;

public class Aluno {

    private int idAluno;
    private String mat;
    private String nome;

    public Aluno(int idAluno, String mat, String nome) {
        this.idAluno = idAluno;
        this.mat = mat;
        this.nome = nome;
    }

    public int getIdAluno() {
        return idAluno;
    }

    public String getMat() {
        return mat;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "idAluno=" + idAluno +
                ", mat='" + mat + '\'' +
                ", nome='" + nome + '\'' +
                '}';
    }
}