package model;

public class Professor {

    private int idProf;
    private String matProf;
    private String nome;

    public Professor(int idProf, String matProf, String nome) {
        this.idProf = idProf;
        this.matProf = matProf;
        this.nome = nome;
    }

    public int getIdProf() {
        return idProf;
    }

    public String getMatProf() {
        return matProf;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Professor{" +
                "idProf=" + idProf +
                ", matProf='" + matProf + '\'' +
                ", nome='" + nome + '\'' +
                '}';
    }
}