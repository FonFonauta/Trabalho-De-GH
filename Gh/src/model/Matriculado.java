package model;

public class Matriculado {

    private int idMatriculado;
    private Aluno aluno;
    private Turma turma;

    public Matriculado(int idMatriculado,
                       Aluno aluno,
                       Turma turma) {

        this.idMatriculado = idMatriculado;
        this.aluno = aluno;
        this.turma = turma;
    }

    public int getIdMatriculado() {
        return idMatriculado;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Turma getTurma() {
        return turma;
    }

    @Override
    public String toString() {
        return "Matrícula: " + idMatriculado +
                " | Aluno: " + aluno.getNome() +
                " | Turma: " + turma.getDisciplina().getNome();
    }
}