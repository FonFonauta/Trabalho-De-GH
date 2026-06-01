package model;

public class Realiza {

    private int idRealiza;
    private double nota;
    private Matriculado matriculado;
    private Prova prova;

    public Realiza(int idRealiza,
                   double nota,
                   Matriculado matriculado,
                   Prova prova) {

        this.idRealiza = idRealiza;
        this.nota = nota;
        this.matriculado = matriculado;
        this.prova = prova;
    }

    public int getIdRealiza() {
        return idRealiza;
    }

    public double getNota() {
        return nota;
    }

    public Matriculado getMatriculado() {
        return matriculado;
    }

    public Prova getProva() {
        return prova;
    }

    @Override
    public String toString() {
        return "Aluno: " +
                matriculado.getAluno().getNome() +
                " | Nota: " + nota +
                " | Prova: " +
                prova.getCodProva();
    }
}