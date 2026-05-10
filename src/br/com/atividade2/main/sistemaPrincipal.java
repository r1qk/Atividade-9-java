package br.com.atividade2.main;

//Importamos a classe Cachorro para que o sistema a reconheça
// Importando todas as classes model de uma vez
import br.com.atividade2.model.*;

//Listas
import java.util.ArrayList;
import java.util.List;

public class sistemaPrincipal {

    public static void main(String[] args) {

        // Criando lista
        List<Pet> registros = new ArrayList<>();
        // Registro 1
        Dono ana = new Dono("Ana Silva", 21);
        registros.add(new Cachorro("Mike", 10, ana, false));

        // Registro 2
        Dono lucas = new Dono("Lucas Coffers", 22);
        registros.add(new Gato("Lumi", 3, lucas, true));

            
        System.out.println("--- Exibindo Animais ---");

        int contador = 1;
        // Exibindo os dados no Console
        for(Pet pet : registros) {
            System.out.println("Registro " + contador);
            // Testando interface na classe Dono
            System.out.println(pet.getTutor().getDescricao());
            // Testando interface na classe Pet
            System.out.println(pet.getDescricao());
            contador += 1;
            System.out.println();
        }



    
    }

}
