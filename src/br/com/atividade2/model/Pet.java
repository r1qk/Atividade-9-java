package br.com.atividade2.model; 

public abstract class Pet implements Descricao {

    //Atributos simples
    private String nome;
    private int idade;

    // Atributos de Associação
    private Dono tutor;

    public Pet(String nome, int idade, Dono tutor) {
    this.setNome(nome);
    this.setIdade(idade);
    this.tutor = tutor;
    }

    // Regras de negócio

    public void trocarNome (String novo_nome) {
        if (novo_nome == null) {
            System.out.println("Nenhum nome foi digitado.");
            return;
        }

        if (novo_nome.length() == 1) {
            System.out.println("Digite um nome com mais letras!");
            return;
        }

        String mensagem2 = String.format("Nome de %s foi alterado para %s! ", this.nome, novo_nome); 
        this.nome = novo_nome;
        System.out.println(mensagem2);
        return;
    }

    public abstract String emitirSom();

    // Setters
    private void setNome(String nome) {
        this.nome = nome;
    }

    private void setIdade(int idade) {
        if (idade >= 0 && 30 >= idade) {
            this.idade = idade;
        } else {
            System.out.println("Erro: idade inválida!");
        }
    }

    // Getters 
    public String getNome() {
        return this.nome;
    }

    public int getIdade() {
        return this.idade;
    }

    public Dono getTutor() {
        return this.tutor;
    }

    // Descricao de Implements 
    public String getDescricao() {
        return "Animal: " + this.nome + " | Idade: " + this.idade;
    }

}