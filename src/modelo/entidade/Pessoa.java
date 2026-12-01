package src.modelo.entidade;

import java.util.Objects;

public class Pessoa {
    private String matricula;
    private String nome;

    public Pessoa(String matricula, String nome) throws IllegalArgumentException {
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("Erro! Matricula inválida.");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Erro! Nome inválido.");
        }

        this.matricula = matricula;
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Matricula: " + matricula + " | Nome: " + nome;
    }
}
