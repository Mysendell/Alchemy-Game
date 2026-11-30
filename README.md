# Alchemy-Game

Você é um estudante de alquimia e precisa entregar um trabalho que você ainda não começou ainda hoje. Para formular a entrega, você deve pesquisar e experimentar usando itens adquiridos pela escola, e, além disso, sintetizar corretamente o composto.

O jogo se passa em uma academia para alquimistas, com vários andares e corredores labirínticos, contendo acervos milenares e vastos jardins no qual é possível adquirir ingredientes. 

Você terá que usar os conhecimentos adquiridos durante sua exploração para navegar o seu ambiente e finalizar a receita. 

Abra portas, leia livros, encontre e faça novos caminhos para impressionar o seu professor com suas habilidades de alquimia medíocres. Mas, talvez, a próxima oportunidade está logo adiante. 

Mecânicas: 

- explorar a escola
- inspecionar, coletar e usar itens
- ler livros e notas
- falar com npcs
- fazer compostos de alquimia e usá-los de maneiras inexperadas

---

Para compilar<br>
``mvn compile``

Apos compilado, para executar<br>
``mvn exec:java``

---

O jogo é composto por várias salas, comandos e items.

### Mapa

As salas iniciais, e os items contidos na mesma são
armazenadas em um arquivo JSON em [mapa](/src/main/resources/mapa)
O formato válido é um objeto contendo três chaves:<br>
- sala, que contém um array, com cada elemento descrevendo uma sala
  - codigo
  - descrição \[tr]
  - nome \[tr]
  - tipo (tipos a serem decididos)
  - items, que é um array contendo o código dos items contidos na sala
- transições, contém uma chave para cada sala que possue transições, cada chave descreve
  - direção \[tr]
  - sala destino
- inicio, código da sala onde o jogador começará o jogo
<br>
Linhas marcadas com \[tr] contém uma chave de tradução invés do valor puro

### Local

Um local é um objeto que implemente ILocal, como uma sala, possue saídas,
pode ou não estar fechado, nome, descrição e código.


### Tradução

O jogo imprime e lê valores por chaves, como *direcao.norte*
caso queira imprimir algo ao usuário, o ideal é criar uma nova chave
no arquivo de tradução encontrados em [linguagem](/src/main/resources/linguagem)
e usar os métodos disponibilizados pela classe Linguagem para traduzi-lo.
Garantindo assim que o jogo suporte novas línguas, desde que exista um arquivo
contendo todas as chaves para ela.<br>
O método getTextoFormatado inclusive permite juntar várias chaves e valores estáticos.
O formato do arquivo json é simples, contém três chaves:
- comandos, lista o nome comandos disponíveis no formato nome_comando : chave comando
- direções, lista das direções reconhecidas no formato nome_direção : chave direção
- texto, todo outro texto traduzível do jogo, no formato chave_texto : texto_traduzido

### Comandos

Comandos são o principal jeito de interação do jogador, e são definidos da seguinte maneira.<br>
Para cada comando válido existe um valor no Enum ComandosValidos, esse valor deve especificar
o nome do comando, qual a chave desse comando no arquivo de tradução 
(anotação @SerializedName) e deve implementar o método executar, definindo a sua função. <br>
A classe Comando possue um comando válido e seus parâmetros, ao executar este comando retorna
um objeto da classe Resultado.<br>
Um objeto Resultado contém a mensagem de retorno do comando, se ele sucediu e se o jogo deveria fechar.<br>
O formato de um comando é \[nome_comando] \[parâmetros], separado por um espaço.
