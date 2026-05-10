package br.com.atividade2.model; 

//Classe
    public class Gato extends Pet {
        // Atributos Simples Exclusivo de cão
        private boolean indoor;

        // Construtor da classe Gato
        public Gato(String nome, int idade, Dono tutor, boolean indoor) {
            super(nome, idade, tutor);
            this.setIndoor(indoor);
        }
    
    // Regras de negócio
    @Override
    public String emitirSom() {
        return "Miau!";
    }

    // Get
    // É ou não é (get)
    public String isIndoor() {
        if (this.indoor == true) {
            return "Sim";
        } else {
            return "Não";
        }
    }
    
    @Override
    public String getDescricao() {
        return super.getDescricao() + " | Indoor: " + isIndoor();
    }

    // Set
    private void setIndoor(boolean indoor) {

        this.indoor = indoor;
    }

}
