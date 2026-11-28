# Alchemy-Game

[descrição do jogo]

---

Para compilar<br>
``mvn compile``

Apos compilado, para executar<br>
``mvn exec:java``

---

O jogo é composto por várias salas, comandos e items.

### Mapa

As salas iniciais, e os items contidos na mesma são
armazenadas em um arquivo JSON em [mapa](/src/main/resources/mapa)<br>
O formato válido é um objeto contendo três chaves:<br>
- sala, que contém um array, com cada elemento descrevendo uma sala
  - codigo
  - descrição \[tr]
  - nome \[tr]
  - items, que é um array contendo o código dos items contidos na sala
- portas, que contém um array, com cada elemento descrevendo uma porta
  - codigo
  - descrição \[tr]
  - aberta, boolean que define se ela começa aberta
  - composto, o composto que a porta é feito de \[opcional]
  - necessarios, compostos necessarios para que a porta funcione \[opcional]
- transições, contém uma chave para cada sala que possue transições, cada chave descreve
  - bidirecional, boolean se a transicao deve sir unidirecional ou nao
  - direçãoIda, direçao dessa sala para a outra \[tr]
  - para destino
  - direcaoVolta, caso bidirecional, a direção para voltar para esta sala \[tr]
  - porta, caso bidirecional, porta entre as duas salas \[opcional]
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
- comandos, lista o nome comandos disponíveis no formato nome_comando : chave_comando
- direções, lista das direções reconhecidas no formato nome_direção : chave_direção
- itens, lista dos itens reconhecidos pelo jogo, no formato codigo_item : chave_item
- objetos, lista dos objetos reconhecidas no formato codigo_objeto : chave_objeto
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

### Itens
Itens são definidos em um json em [item](/src/main/resources/item), items podem ser usados para
interagir com portas e objtos.
O formato válido contem apenas um array, cada um contendo um item:
- codigo
- nome, nome do item\[tr]
- descricao, descricao do item \[tr]
- peso, um double representando o peso
- composto, composto que o item é feito do \[opcional]
- catalizador, catalizador que o item representa \[opcional]<br>
So existe um de cada item, encontrado em ItemControlador

### Alquimia
O sistema de alquimia funciona atravez de compostos contendo particulas
Um composto é um int[] com cada posição representado uma particula, a dois jeitos de alterar um composto
- combinação, realizado em um caldeirão, o usuario adiciona items e catalizadores que segue as regras definidas abaixo
- Transmutação, transforma um composto, um número limitado de items é adicionado, o catalizador vai usar apenas
as propriedades remove e cria, e ambas são aplicadas diretamente no resultado.<br>

e as operações feitas sobre elas definido em [alquimia](/src/main/resources/item), o json de alquimia
contém três chaves, cada uma contendo um array:
- particulas, as particulas base
  - nome \[tr]
  - numero, um numero primo que representa esta particula
  - antiNome, nome opcional para a versão negativa da particula \[tr] \[opcional]
- compostos, os compostos pre-definidos
  - elementos, o composto em si
  - nome, o nome do compost \[tr]
- catalizadores, os catalizadores que agem sobre os compostos
  - junta, composto que será dissolvido
  - separa, composto que será adicionado ao resultado
  - cria, produto adicional também adicionado ao resultado
  - remove, custo adicional removido da parte dissolvido ou solida
  - nome, nome do catalizador \[tr]

### Objeto
Objetos representam coisas dentro de uma sala, como uma alavanca, uma estande de livros, ou similares
são definidos em [objeto](/src/main/resources/mapa). Um objeto base tem esse parametros:
- tipo, o tipo do objeto
- codigo
- nome, \[tr]
- descricao, \[tr]
- requerimentos, lista de items necessarias para user este objetos \[opcional] <br>
Existem algums tipos de objetos pre-definidos:
- Alavanca, um objeto deste tipo tambem deve conter:
  - abre, codigo da porta que esta alavanca abre
  - succeso, mensagem em caso de sucesso \[tr]
  - falha, mensagem em caso de falha \[tr]
- Caldeirao, nenhum parametro adicional
- Mesa de Transmutacao, nenhum parametro adicional
- Puzzle, não é um tipo por si so, mas é a base para os tipos seguintes:
  - inicial, o composto inicial do puzzle
  - alvo, array com compostos validos para solucao
  - pureza, varia de 1 a 0, diz qual longe de um alvo a resposta do usuario pode ter, 1 significa que tem que ser identico
  - usos, o número maximo de items que uma solução pode conter
- CaixaPuzzle, puzzle que dá um item ao usuario:
  - item, codgio do item que o usuario recebera
- PortaPuzzle
  - porta, codigo da porta que sera aberta
- TestePuzzle, puramente para testar o usuario, não possui recompensa