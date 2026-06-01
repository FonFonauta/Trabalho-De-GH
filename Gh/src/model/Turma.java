package model;

public class Turma {

    private int idTurma;
    private String turno;
    private String dia;
    private String hi;
    private String hf;
    private Disciplina disciplina;
    private Professor professor;

    public Turma(int idTurma, String turno, String dia,
                 String hi, String hf,
                 Disciplina disciplina,
                 Professor professor) {

        this.idTurma = idTurma;
        this.turno = turno;
        this.dia = dia;
        this.hi = hi;
        this.hf = hf;
        this.disciplina = disciplina;
        this.professor = professor;
    }

    public int getIdTurma() {
        return idTurma;
    }

    public String getTurno() {
        return turno;
    }

    public String getDia() {
        return dia;
    }

    public String getHi() {
        return hi;
    }

    public String getHf() {
        return hf;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public Professor getProfessor() {
        return professor;
    }

    @Override
    public String toString() {
        return "Turma ID: " + idTurma +
                " | Disciplina: " + disciplina.getNome() +
                " | Professor: " + professor.getNome() +
                " | Dia: " + dia +
                " | Turno: " + turno +
                " | Horário: " + hi + " às " + hf;
    }
}