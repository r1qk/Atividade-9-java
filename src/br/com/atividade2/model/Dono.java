package br.com.atividade2.model;

public class Dono implements Descricao {
    
    private String nome;
    private int idade;
    
    public Dono (String nome, int idade) {
        this.setDono(nome);
        this.setIdade(idade);
    }

    // Getters

    public String getDono() {
        return this.nome;
    }

    public int getIdade() {
        return this.idade;
    }

    // Descricao de Implements
    public String getDescricao() {
        return "Dono: " + this.nome + " | Idade: " + this.idade;
    }

    //Setters

    private void setDono (String novoNome) {
        if (novoNome != null && !novoNome.trim().isEmpty()) {
            this.nome = novoNome;
        } else {
            System.out.println("Erro: nome inválido!");
        }
    }

    private void setIdade (int novaIdade) {
        if (novaIdade != 0) {
            this.idade = novaIdade;
        } else {
            System.out.println("Erro: idade inválida!");
        }
    }

    // Regra de negócio
    public void atualizarNome(String novoNome) {
        System.out.println("Atualizando nome...");
        this.setDono(novoNome);
    }

    public void atualizarIdade(int novaIdade) {
        System.out.println("Atualizando idade...");
        this.setIdade(novaIdade);
    }
}
