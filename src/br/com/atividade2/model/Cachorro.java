package br.com.atividade2.model; 

//Classe
    public class Cachorro extends Pet {
        // Atributos Simples Exclusivo de cão
        private boolean isGuia;

        // Construtor da classe Cachorro
        public Cachorro(String nome, int idade, Dono tutor, boolean isGuia) {
            super(nome, idade, tutor);
            this.setCaoGuia(isGuia);
        }
    
    // Regras de negócio
    @Override
    public String emitirSom() {
        return "Au Au!";
    }

    // Get
    // É ou não é (get)
    public String isCaoGuia() {
        if (this.isGuia == true) {
            return "Sim";
        } else {
            return "Não";
        }
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " | Indoor: " + isCaoGuia();
    }

    // Set
    private void setCaoGuia(boolean isGuia) {
        this.isGuia = isGuia;
    }

}
