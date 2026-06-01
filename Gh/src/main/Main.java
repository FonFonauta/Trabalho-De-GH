package main;

import repository.BancoMemoria;

public class Main {

    public static void main(String[] args) {

        BancoMemoria.carregarDados();

        System.out.println("===== LISTA DE ALUNOS =====");
        BancoMemoria.alunos.forEach(System.out::println);
        
        System.out.println("===== LISTA DE PROFESSORES =====");
        BancoMemoria.professores.forEach(System.out::println);
        
        System.out.println("===== LISTA DE DISCIPLINAS =====");
        BancoMemoria.disciplinas.forEach(System.out::println);
    }
}