# Atividade da aula 9 de Java
Nome: Riquelme Santos da Mata  
Turma: CCPH2

## Documentação da atividade realizada na aula 9
A atividade é uma continuação da atividade 9, onde precisamos aplicar o conceito de polimorfismo no projeto pessoal.

### Repositório model
Foi criada uma interface com o método *Descricao*, possuindo o método *getDescricao*. Esse método foi utilizado na classe *Dono* e na classe *Pet* que, consequentemente, é herdado pelas classes filhas *Cachorro* e *Gato*.
```
public interface Descricao {
    String getDescricao();
}
```
As classe *Pet* e *Dono* receberam a palavra chave implemetns junto com o nome da interface. Com isso, passamos o método que deve ser definido em cada classe.
```
public class Dono implements Descricao {
    //conteúdo da classe
}

public abstract class Pet implements Descricao {
    // conteúdo da classe
}
```
### Exibindo os resultados
<img src="resultado.png" width=400 height=198,11 alt="Diagrama Astah">

### Diagrama - ASTAH
<img src="diagrama9_img.png" width=500 height=426,59 alt="Diagrama Astah">

### Perguntas de reflexão
"Por que Java permite herança simples (apenas uma mãe), mas múltipla implementação de interfaces (vários contratos)?

Resposta: Java permite que uma classe herde de apenas uma classe mãe, mas implemente quantas interfaces quiser. Essa decisão de design não é arbitrária — ela resolve um problema clássico conhecido como o problema do diamante. 

Imagine que CarroEletrico pudesse herdar de Veiculo e de Bateria ao mesmo tempo, e que ambas as classes tivessem um método chamado ligar(). No momento em que alguém chamasse carro.ligar(), o compilador não saberia qual implementação executar.

---

"Por que, então, no código, precisamos EXPLICITAMENTE dizer ao Java que Veiculo é abstract? Por que ele não deduz isso sozinho?"

Resposta: Porque o Java não conhece suas regras de negócio. Ele enxerga sintaxe, não intenção. O abstract é a forma de comunicar ao compilador — e à sua equipe — que aquela classe existe só como molde.

---

"Se esquecermos de colocar abstract, qual o risco que corremos? Alguém pode criar new Veiculo() e quebrar a lógica do nosso sistema?""

Resposta: Sem abstract, new Veiculo() compila normalmente. Você cria um objeto sem significado real, com comportamento genérico ou incompleto, e o sistema não quebra na hora — ele se comporta errado. Bug silencioso, descoberto tarde, no pior momento.
