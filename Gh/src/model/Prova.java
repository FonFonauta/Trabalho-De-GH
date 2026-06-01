package model;

public class Prova {

    private int idProva;
    private String codProva;
    private String situacao;
    private Turma turma;

    public Prova(int idProva,
                 String codProva,
                 String situacao,
                 Turma turma) {

        this.idProva = idProva;
        this.codProva = codProva;
        this.situacao = situacao;
        this.turma = turma;
    }

    public int getIdProva() {
        return idProva;
    }

    public String getCodProva() {
        return codProva;
    }

    public String getSituacao() {
        return situacao;
    }

    public Turma getTurma() {
        return turma;
    }

    @Override
    public String toString() {
        return "Prova: " + codProva +
                " | Situação: " + situacao +
                " | Disciplina: " +
                turma.getDisciplina().getNome();
    }
}