# Alchemy-Game

Um jogo de puzzle e exploração customizável que se passa em um instituto de alquimia.

IA generativa não foi usada de nenhuma forma neste projeto.

O diagrama de classes pode ser encontrado em [diagramaAlchemia.png](diagramaAlchemia.png).

---

Para compilar<br>
``mvn compile``

Após compilado, para executar<br>
``mvn exec:java``

---

O jogo é composto por várias salas, comandos e itens.

### Mapa

As salas iniciais e os items contidos na mesma são
armazenadas em um arquivo JSON em [mapa](/src/main/resources/mapa)<br>
O formato válido é um objeto contendo três chaves:<br>
- sala, que contém um array, com cada elemento descrevendo uma sala
  - código
  - descrição \[tr]
  - nome \[tr]
  - itens, que é um array contendo o código dos itens contidos na sala
- portas, que contém um array, com cada elemento descrevendo uma porta
  - codigo
  - descrição \[tr]
  - aberta, boolean que define se ela começa aberta
  - composto, o composto de que a porta é feito \[opcional]
  - necessarios, compostos necessários para que a porta funcione \[opcional]
- transições, contém uma chave para cada sala que possui transições, cada chave descreve
  - bidirecional, boolean se a transição deve ser unidirecional ou não
  - direçãoIda, direção dessa sala para a outra \[tr]
  - para destino
  - direcaoVolta, caso bidirecional, a direção para voltar para esta sala \[tr]
  - porta, caso bidirecional, porta entre as duas salas \[opcional]
- inicio, código da sala onde o jogador começará o jogo
<br>
Linhas marcadas com \[tr] contém uma chave de tradução em vez do valor puro

### Local

Um local é um objeto que implementa ILocal, Como uma sala, possui saídas,
pode ou não estar fechado, nome, descrição e código.


### Tradução

O jogo imprime e lê valores por chaves, como *direcao.norte*
caso queira imprimir algo ao usuário, o ideal é criar uma chave
no arquivo de tradução encontrados em [linguagem](/src/main/resources/linguagem)
e usar os métodos disponibilizados pela classe Linguagem para traduzi-lo,
garantindo assim que o jogo suporte novas línguas, desde que exista um arquivo
contendo todas as chaves para ela.<br>
O método getTextoFormatado, inclusive, permite juntar várias chaves e valores estáticos.
O formato do arquivo json é simples, contém três chaves:
- comandos, lista o nome comandos disponíveis no formato nome_comando : chave_comando
- direções, lista das direções reconhecidas no formato nome_direcao : chave_direcao
- itens, lista dos itens reconhecidos pelo jogo, no formato codigo_item : chave_item
- objetos, lista dos objetos reconhecidos no formato codigo_objeto : chave_objeto
- texto, todo outro texto traduzível do jogo, no formato chave_texto : texto_traduzido

### Comandos

Comandos são o principal jeito de interação do jogador, e são definidos da seguinte maneira.<br>
Para cada comando válido existe um valor no Enum ComandosValidos. Esse valor deve especificar
o nome do comando, qual a chave desse comando no arquivo de tradução 
(anotação @SerializedName) e deve implementar o método executar, definindo a sua função. <br>
A classe Comando possui um comando válido e seus parâmetros. Ao executar, este comando retorna
um objeto da classe Resultado.<br>
Um objeto Resultado contém a mensagem de retorno do comando, se ele sucediu e se o jogo deveria fechar.<br>
O formato de um comando é \[nome_comando] \[parâmetros], separado por um espaço.

### Itens
Itens são definidos em um json em [item](/src/main/resources/item). Itens podem ser usados para
interagir com portas e objetos.
O formato válido contém apenas um array, cada um contendo um item:
- codigo
- nome, nome do item\[tr]
- descricao, descrição do item \[tr]
- peso, um double representando o peso
- composto, composto de que o item é feito \[opcional]
- catalisador, catalisador que o item representa \[opcional]<br>
Só existe um de cada item, encontrado em ItemControlador

### Alquimia
O sistema de alquimia funciona através de compostos contendo partículas
Um composto é um int[] com cada posição representado uma partícula. Há dois jeitos de alterar um composto
- combinação, realizado em um caldeirão. O usuário adiciona itens e catalisadores que seguem as regras definidas abaixo
- transmutação, transforma um composto, um número limitado de items é adicionado. O catalisador vai usar apenas
as propriedades remove e cria, e ambas são aplicadas diretamente no resultado.<br>

E as operações feitas sobre elas definido em [alquimia](/src/main/resources/item). O json de alquimia
contém três chaves, cada uma contendo um array:
- particulas, as partículas base
  - nome \[tr]
  - numero, um número primo que representa esta partícula
  - antiNome, nome opcional para a versão negativa da partícula \[tr] \[opcional]
- compostos, os compostos pré-definidos
  - elementos, o composto em si
  - nome, o nome do compost \[tr]
- catalisadores, os catalisadores que agem sobre os compostos
  - junta, composto que será dissolvido
  - separa, composto que será adicionado ao resultado
  - cria, produto adicional também adicionado ao resultado
  - remove, custo adicional removido da parte dissolvido ou solida
  - nome, nome do catalisador \[tr]

### Objeto
Objetos representam coisas dentro de uma sala, como uma alavanca, uma estante de livros ou similares
são definidos em [objeto](/src/main/resources/mapa). Um objeto base tem esses parâmetros:
- tipo, o tipo do objeto
- codigo
- nome, \[tr]
- descricao, \[tr]
- requerimentos, lista de items necessários para usar este objeto \[opcional] <br>
Existem alguns tipos de objetos pré-definidos:
- Alavanca, um objeto deste tipo também deve conter:
  - abre, código da porta que esta alavanca abre
  - sucesso, mensagem em caso de sucesso \[tr]
  - falha, mensagem em caso de falha \[tr]
- Caldeirão, nenhum parâmetro adicional
- Mesa de Transmutação, nenhum parâmetro adicional
- Puzzle, não é um tipo por si só, mas é a base para os tipos seguintes:
  - inicial, o composto inicial do puzzle
  - alvo, array com compostos válidos para solução
  - pureza, varia de 1 a 0, diz qual longe de um alvo a resposta do usuário pode ter (1 significa que tem que ser idêntico)
  - usos, o número máximo de itens que uma solução pode conter
- CaixaPuzzle, puzzle que dá um item ao usuário:
  - item, código do item que o usuário receberá
- PortaPuzzle
  - porta, código da porta que será aberta
- TestePuzzle, puramente para testar o usuário, não possui recompensa