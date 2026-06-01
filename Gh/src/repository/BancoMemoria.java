package repository;

import java.util.ArrayList;
import java.util.List;

import model.Aluno;
import model.Disciplina;
import model.Professor;

public class BancoMemoria {

    public static List<Aluno> alunos = new ArrayList<>();
    public static List<Professor> professores = new ArrayList<>();
    public static List<Disciplina> disciplinas = new ArrayList<>();

    public static void carregarDados() {

        // ALUNOS
        alunos.add(new Aluno(1, "456", "MARTA"));
        alunos.add(new Aluno(2, "789", "CARLOS"));
        alunos.add(new Aluno(3, "987", "PEDRO"));
        alunos.add(new Aluno(4, "356", "MARTASA"));
        alunos.add(new Aluno(5,"777","CAOSRO"));
        alunos.add(new Aluno(6,"889","PEDRORLO"));
        alunos.add(new Aluno(7,"376","MARVA"));
        alunos.add(new Aluno(8,"787","CARLOS PEDRO 2"));
        alunos.add(new Aluno(9,"188","PERO CARLOS"));
        alunos.add(new Aluno(10,"156","MARIA RITA"));
        alunos.add(new Aluno(11,"177","CARLOS PEDRO"));
        alunos.add(new Aluno(12,"588","PEDW CARLOS"));
        alunos.add(new Aluno(13,"379","MARVI"));
        
        // PROFESSORES
        professores.add(new Professor(21, "P01", "GEORGE"));
        professores.add(new Professor(22, "P02", "HAMILTON"));
        professores.add(new Professor(23, "P03", "COSTA"));
        professores.add(new Professor(24, "P04", "CARLOS"));
        professores.add(new Professor(25, "P05", "JEAN"));
       
        // DISCIPLINAS
        disciplinas.add(new Disciplina(1, "D01", "BANCO DE DADOS"));
        disciplinas.add(new Disciplina(2, "D02", "ANALISE OO"));
        disciplinas.add(new Disciplina(3, "D03", "ENGENHARIA DE SOFTWARE"));
        disciplinas.add(new Disciplina(4, "D04", "GESTÃO DE PROJETOS"));
        disciplinas.add(new Disciplina(5, "D05", "CALCULO"));
        disciplinas.add(new Disciplina(6, "D06", "FISICA"));
    }
}