# Linguagem de Programação II - Trabalho Unidade 03 - Sistema de Delivery

**Professor:** Jefferson Gomes Dutra

## Integrantes:

Caio Victor Fernandes Freire - 20240023590 (35T56)  
João Davi dos Santos Araújo - 20250039243 (35T34)  
Maria Letícia de Moura Silva - 20230069862 (35T56)  
Pedro Melo Arruda - 20240006507 (35T34)

**Github:** https://github.com/caiovictor4884/LP2_Delivery

**Apresentação:** T34 Online

## Sobre o Projeto:

Como solicitado pelo professor, o projeto consiste em uma aplicação em Java que simula, de forma simplificada — sem banco de dados, por exemplo —, um sistema de delivery de comida. O foco do projeto é implementar os conhecimentos aprendidos em sala de aula (como herança, polimorfismo, persistência de arquivos, entre outros) em um cenário semelhante ao da realidade.

Foi escolhido um sistema de delivery porque ele apresenta um nível de complexidade adequado para a disciplina — sendo até utilizado como exemplo em sala de aula em determinados conteúdos — e possui um funcionamento intuitivo, uma vez que todos os integrantes do grupo estão familiarizados com os rudimentos de um sistema de delivery, por ser algo do dia a dia.

## Como Executar:

**Pré-requisitos:** JDK 8 ou superior e os arquivos `.java` disponíveis no GitHub.

No terminal, execute:

```bash
javac *.java
java Main
```

Uma pasta chamada `dados` será gerada automaticamente. O grupo optou por deixar essa responsabilidade na `Main.java`, por organização.

Na primeira execução da `Main.java`, são criados 3 usuários: 2 clientes e 1 restaurante (ainda existe a opção de cadastrar mais usuários).

Além disso, na primeira execução, dentro da pasta `dados`, haverá um cardápio com alguns itens. Falaremos mais sobre isso em breve.

## Sobre os Arquivos:

### Entidade:

Classe abstrata que representa quem utiliza o sistema: os clientes, que fazem pedidos, e o restaurante, que tem acesso a todo o sistema.

Garante que clientes e restaurantes tenham ID, nome, senha e e-mail para login.

- Atributos privados para proteção e encapsulamento.

**Métodos:**

- `getId` (concreto): utilizado pelo `SistemaAutenticacao` e pelo `GerenciadorArquivos` para devolver o ID, pois precisam verificar se ele corresponde ao esperado e gravá-lo em um dos arquivos `.txt`, respectivamente.
- `getNome` (concreto): devolve o nome. Utilizado pela Main para exibir uma mensagem e pelo `Pedido.exibir` para gravação.
- `getSenha`: devolve a senha. Utilizado pelo login e pela gravação.
- `getEmail`: devolve o e-mail. Utilizado pelo login, pela verificação de e-mail e pela gravação.
- `consultarCardapio` e `verFilaPedidos` (abstratos): cada subclasse deve implementá-los à sua maneira. Controlam o que o usuário pode visualizar: o cliente vê apenas os itens disponíveis e somente os próprios pedidos, enquanto o restaurante vê todos os produtos e todos os pedidos.

### Cliente:

Herda de Entidade.

Representa quem utiliza o sistema para fazer uma compra. Adiciona itens ao carrinho e transforma esse carrinho em um pedido.

Serve como ponto de entrada, mas são as outras classes que realizam o trabalho de fato (validações, buscas, cálculos etc.).

**Atributos:** ID, nome, senha e e-mail, garantidos pela classe Entidade. Além disso, possui um carrinho que é criado vazio.

**Métodos:**

- `consultarCardapio`: método abstrato de Entidade. Controla o que o cliente tem permissão para visualizar: apenas produtos disponíveis. Não realiza validações, apenas conecta o cardápio ao carrinho, que é responsável por elas.
- `removerDoCarrinho`: chama o método `removerProduto` do carrinho para remover um produto. Lança `CarrinhoException` se o produto não estiver no carrinho.
- `verCarrinho`: chama o método `exibir` do carrinho para mostrar os itens e o subtotal.
- `verFilaPedidos`: chama `fila.consultar_meus_pedidos` para visualizar os próprios pedidos.
- `fazerPedido`: é o cerne da classe. Transforma o carrinho em um pedido. Cria um pedido, verificando exceções como carrinho vazio ou pagamento nulo, e calcula o subtotal, o frete e o valor final (subtotal + frete = valor final). Ao final, cria um novo carrinho vazio para o cliente.

### Restaurante:

Herda de Entidade.

Representa o administrador do sistema: gerencia o cardápio e cuida dos pedidos.

**Atributos:** não possui atributos próprios, utilizando apenas os herdados.

**Métodos:**

- `consultarCardapio`: mostra todos os produtos, disponíveis ou não. Método abstrato de Entidade. Chama `cardapio.percorrer`.
- `cadastrarProduto`: chama `cardapio.adicionar`. A classe Cardapio realiza as validações de nome e preço e também gera o ID. Pode lançar `ProdutoException`.
- `editarProduto`: chama `cardapio.editar`, que abre o menu interativo para editar nome, preço ou disponibilidade.
- `removerProduto`: chama `cardapio.remover` para remover um produto com base no ID fornecido.
- `verFilaPedidos`: chama `fila.consultar`. Mostra todos os pedidos, em ordem de prioridade. Método abstrato de Entidade.
- `pegarProximoPedido`: chama `pedido.proximo`. Retira o próximo elemento da fila. Se ela estiver vazia, lança `FilaVaziaException`.
- `avancarPedido`: chama `pedido.avancar`. Passa o pedido para a próxima etapa. Pode lançar `PedidoException`.
- `cancelarPedido`: chama `pedido.cancelar` e, depois, `fila.remover`. O método `pedido.cancelar` é responsável por lançar a exceção, portanto, a remoção só acontece se o cancelamento for permitido. Não é permitido cancelar pedidos que estejam a caminho, já entregues ou já cancelados. Caso o cancelamento não seja permitido, o fluxo normal do pedido é mantido.

### Produto:

Representa um item do cardápio.

**Atributos:** todos privados: ID, nome, preço e disponibilidade.

Utiliza `BigDecimal` para evitar imprecisões nos valores monetários.

Possui validações nos setters e no construtor: não permite nome vazio ou preço menor ou igual a zero. Todo produto é criado como disponível.

**Métodos:**

- `validarNome` e `validarPreco`: reutilizados pelo construtor e pelos setters.
- `getId`, `getNome`, `getPreco` e `isDisponivel`: métodos de leitura.
- `setNome` e `setPreco`: validam e alteram as informações do produto. São utilizados pelo restaurante.
- `tornarDisponivel`: altera a disponibilidade do produto.
- `exibir`: imprime o produto ( [ID] nome - R$ preço (status)).

### Cardápio:

Guarda a lista de produtos e é a única classe responsável por criar, buscar, editar e remover produtos, o que facilita bastante a organização.

Possui as regras de nome único e geração de ID.

**Atributos:** lista de produtos e `proximoId` (controla os IDs para que não haja repetição).

**Métodos:**

- `adicionar`: cria o Produto (que realiza suas próprias validações), recusa nomes repetidos, incrementa o ID somente depois de passar pelas validações e aplica a disponibilidade. Lança `ProdutoException`.
- `getProdutos`: devolve uma cópia da lista (encapsulamento). Utilizado na gravação.
- `restaurar`: recoloca um produto vindo do arquivo com o mesmo ID e atualiza `proximoId` para o maior ID + 1. Utilizado no carregamento.
- `buscarPorNome`: procura um produto pelo nome. Devolve `null` se não encontrar. Utilizado pelo cliente e na verificação de nomes repetidos.
- `buscarPorId`: procura um produto pelo ID. Devolve `null` se não encontrar. Utilizado pelo restaurante para editar e remover.
- `remover`: solicita um ID no terminal e remove o produto.
- `percorrer`: mostra todos os produtos (visão do restaurante).
- `percorrerDisponiveis`: mostra somente os produtos disponíveis (visão do cliente).
- `editar`: solicita o ID e abre um menu para editar nome, preço ou disponibilidade. Não permite trocar para um nome já utilizado por outro produto e aceita vírgula no preço.

### Carrinho:

Lista de produtos que o cliente pretende comprar. Possui um mínimo de 1 e um máximo de 3 itens.

As regras sobre o que pode estar no carrinho ficam na própria classe Carrinho.

**Atributos:** limite (estabelecido em 3) e lista de produtos.

**Métodos:**

- `adicionarProduto`: valida se o produto existe, se está disponível e se o carrinho possui menos de 3 itens. Lança `CarrinhoException`.
- `removerProduto`: remove pelo nome. Lança `CarrinhoException` se o produto não estiver no carrinho.
- `calcularSubtotal`: soma os preços utilizando `BigDecimal`.
- `validarLimite`: lança `CarrinhoException` se o carrinho estiver vazio. Utilizado pelo Pedido.
- `getProdutos`: devolve uma cópia da lista.
- `exibir`: mostra o carrinho, os itens e o subtotal.

### Pedido:

Classe mais importante, pois reúne tudo: cliente, carrinho, entrega, pagamento e status do pedido.

É uma classe com estado dinâmico, que só pode ser alterado pelos métodos `avancar` e `cancelar`, nunca por um setter.

O valor final é calculado uma única vez, na criação do pedido.

**Atributos:** `proximoId` (controlador de IDs), ID, cliente, carrinho, entrega, pagamento, status, subtotal, frete e valor final.

**Métodos:**

- `getId`, `getStatus`, `getCliente`, `getEntrega` e `getPagamento`: métodos de leitura (os dois últimos são utilizados para gravação).
- `getProdutos`: devolve uma cópia dos produtos do carrinho. Utilizado na gravação.
- `restaurar` (static): refaz o pedido a partir das informações do arquivo, mantendo o mesmo ID e status. Guarda e restaura o contador de IDs, pois o construtor já consome um ID.
- `avancar`: altera o estado do pedido entre preparação, aguardando entregador, a caminho e entregue, uma etapa por vez. Lança `PedidoException` se o pedido já estiver entregue ou cancelado.
- `cancelar`: só permite o cancelamento antes de o pedido sair para entrega. Lança `PedidoException` se estiver a caminho, entregue ou já cancelado.
- `compareTo`: define qual pedido sai primeiro na fila. A entrega de menor prioridade numérica (turbo) fica na frente; em caso de empate, fica o pedido com o menor ID.
- `exibir`: imprime o recibo com os itens, a entrega, o subtotal, o frete, a forma de pagamento e o valor total.

### StatusPedido:

Enum com os estados do pedido: preparação, aguardando_entregador, a_caminho, entregue e cancelado.

### FilaPedidos:

Fila dos pedidos do restaurante, com prioridade (turbo antes de comum).

Utiliza `PriorityQueue`, que ordena os pedidos pelo método `compareTo` da classe Pedido. A fila não conhece a regra de prioridade: apenas consulta o próprio pedido.

Como a `PriorityQueue` não é percorrida em ordem de prioridade, para exibir os pedidos é feita uma cópia da fila, que depois é ordenada.

**Atributo:** a `PriorityQueue` de pedidos.

**Métodos:**

- `adicionar`: coloca um pedido na fila.
- `remover`: remove um pedido específico (utilizado ao cancelar). Devolve um valor booleano.
- `proximo`: retira e devolve o primeiro pedido. Lança `FilaVaziaException` se a fila estiver vazia.
- `verProximo`: apenas consulta o primeiro pedido, sem retirá-lo. Devolve `null` se a fila estiver vazia.
- `buscarPorId`: procura um pedido pelo ID. Devolve `null` se não encontrar. Utilizado pelo restaurante para avançar e cancelar pedidos.
- `getPedidos`: devolve uma cópia da lista. Utilizado na gravação.
- `tamanho`: informa a quantidade de pedidos.
- `consultar`: mostra todos os pedidos em ordem de prioridade (visão do restaurante).
- `consultar_meus_pedidos`: mostra somente os pedidos de um cliente (visão do cliente).

### Entrega:

Classe abstrata responsável pelas entregas. Define diferentes cálculos de frete e prioridades.

**Polimorfismo:** o Pedido apenas chama os métodos abstratos, sem precisar saber qual é o tipo específico de entrega.

**Métodos abstratos:**

- `calcularFrete`: recebe o subtotal e devolve o valor do frete.
- `getPrioridade`: quanto menor o número, maior a prioridade.
- `getTempoEstimadoMin`: informa o tempo estimado em minutos.
- `getTipo`: informa o nome do tipo de entrega, para exibição.

### EntregaComum:

Herda de Entrega.

Representa a entrega padrão.

**Atributos próprios:** frete fixo de R$ 8,00, mas gratuito para pedidos com valor igual ou superior a R$ 60,00.

**Métodos:**

- `calcularFrete`: R$ 8,00, mas gratuito se o subtotal for igual ou superior a R$ 60,00.
- `getPrioridade`: 2.
- `getTempoEstimadoMin`: 60.
- `getTipo`: "Comum".

### EntregaTurbo:

Herda de Entrega.

Representa a entrega com maior prioridade, mais cara e que nunca é gratuita.

**Atributos:** frete base de R$ 8,00 + taxa turbo de R$ 7,00.

**Métodos:**

- `calcularFrete`: sempre R$ 15,00 (frete base + taxa turbo).
- `getPrioridade`: 1 (fica na frente).
- `getTempoEstimadoMin`: 20.
- `getTipo`: "Turbo".

### Pagamento:

Classe abstrata responsável pelas formas de pagamento. Cada modalidade transforma o total (subtotal + frete) no valor final de uma maneira específica.

**Métodos abstratos:**

- `calcularValorFinal`: recebe o total e devolve o valor que o cliente realmente paga.
- `getTipo`: informa o nome da forma de pagamento, para exibição.

### Pix:

Herda de Pagamento.

**Atributo próprio:** desconto de 5%.

**Métodos:**

- `calcularValorFinal`: calcula o total menos 5% de desconto, arredondado para duas casas decimais (`HALF_UP`).
- `getTipo`: "Pix".

### Cartao:

Herda de Pagamento.

Permite parcelamento em até 3 vezes, com 2% de juros por parcela adicional (1x = 0%, 2x = 2%, 3x = 4%).

**Atributos próprios:** quantidade de parcelas, máximo de 3 parcelas e juros de 2% por parcela adicional.

**Métodos:**

- Construtor: valida se a quantidade de parcelas está entre 1 e 3. Lança `PagamentoException` caso o número de parcelas seja inválido.
- `calcularValorFinal`: calcula o total com os juros, arredondado para duas casas decimais.
- `getTipo`: "Cartão em Nx".
- `getParcelas`: devolve o número de parcelas. Utilizado na gravação.

### SistemaAutenticacao:

Serviço de login e cadastro. Trabalha sobre a lista de Entidade, a mesma que é gravada em arquivo.

Retira o código de autenticação da Main e das entidades.

O cadastro cria somente Clientes: uma conta de restaurante não pode ser criada por qualquer pessoa (controle de autorização).

**Atributo:** `cadastroUsuarios` (lista de Entidade).

**Métodos:**

- Construtor: recebe e guarda a lista de usuários.
- `emailExiste` (private): percorre a lista procurando o e-mail. Utilizado no login e no cadastro.
- `usuario_login`: solicita o e-mail em um loop até que tenha formato válido e exista no sistema. Depois, solicita a senha em outro loop até que esteja correta. Devolve a Entidade logada; a Main utiliza `instanceof` para abrir o menu correspondente.
- `cadastrar_cliente`: solicita nome, e-mail (formato válido e não repetido) e senha (mínimo de 8 caracteres, com pelo menos uma letra e um número, sem espaços). Sorteia um ID entre 1 e 100000 que não entre em conflito com os existentes, cria o Cliente e o adiciona à lista.

### GerenciadorArquivos:

Camada de persistência (métodos static). Grava e carrega três arquivos na pasta `dados`: `usuarios.txt`, `cardapio.txt` e `pedidos.txt`.

Cada registro ocupa uma linha, com os campos separados por ";".

Se o arquivo não existir, o método de carregamento devolve uma lista vazia (para evitar erros na primeira execução). Se uma linha estiver corrompida, a exceção informa o arquivo e a linha.

Os itens dos pedidos guardam o nome e o preço registrados no momento da compra.

**Métodos:**

- `salvarTudo`: chama os três métodos de salvamento.
- `salvarUsuarios`: grava tipo;ID;nome;senha;e-mail (tipo cliente ou restaurante, identificado com `instanceof`).
- `salvarCardapio`: grava ID;nome;preço;disponível.
- `salvarPedidos`: grava ID;ID do cliente;status;entrega;pagamento;parcelas;quantidade de itens e, para cada item, ID do produto;nome;preço.
- `carregarUsuarios`: lê e recria Cliente ou Restaurante conforme o tipo.
- `carregarCardapio`: lê os dados e chama `cardapio.restaurar`.
- `carregarPedidos`: lê e recria cada pedido com `Pedido.restaurar`. Precisa da lista de usuários para localizar o Cliente pelo ID.
- `buscarCliente` (private): encontra o Cliente pelo ID. O pedido precisa apontar para o mesmo objeto da lista.
- `limpar` (private): troca ";" por "," para não quebrar a separação dos campos.
- `gravar` (private): cria a pasta `dados` e escreve as linhas. Converte `IOException` em `PersistenciaException`.
- `ler` (private): lê todas as linhas do arquivo (devolve uma lista vazia se ele não existir).

### Exceções:

Reúne as 6 exceções personalizadas, todas do tipo checked (obrigam o tratamento). As mensagens ficam na classe responsável pelo erro.

- `CarrinhoException`: produto inexistente ou indisponível, carrinho cheio, produto fora do carrinho ou carrinho vazio.
- `PagamentoException`: pedido sem pagamento ou quantidade de parcelas fora do intervalo de 1 a 3.
- `PedidoException`: tentativa de avançar um pedido entregue ou cancelado; tentativa de cancelar um pedido a caminho, entregue ou já cancelado.
- `FilaVaziaException`: tentativa de retirar um pedido de uma fila vazia.
- `ProdutoException`: nome vazio, preço inválido ou nome repetido.
- `PersistenciaException`: falha ao gravar ou ler arquivos, ou quando uma linha está corrompida.

### Main:

Ponto de entrada e interface de terminal. Não possui regras de negócio: apenas lê as opções e chama as classes responsáveis.

Ao iniciar, carrega usuários, cardápio e pedidos. Se não houver usuários, cria 2 clientes, 1 restaurante e um cardápio inicial.

**Menu inicial:** cadastrar, fazer login e sair. No login, o `instanceof` decide entre o menu do cliente e o do restaurante.

Depois de cada ação, grava os três arquivos.

**Métodos:**

- `salvar`: chama `GerenciadorArquivos.salvarTudo` e trata `PersistenciaException`.
- `main`: executa o fluxo descrito acima.

O bloco de testes comentado no final exercita todas as regras sem precisar utilizar o menu.

## Regras não implementadas:

- Controle de estoque dos produtos.
- Horário de funcionamento do restaurante.
- Valor mínimo para fazer um pedido.
- Possibilidade de o cliente cancelar o próprio pedido.
- Endereço do cliente e frete calculado pela distância.
- Cupons de desconto.
- Entregador como classe, vinculado ao pedido (atualmente, "aguardando entregador" é apenas um status).
- Avaliação do pedido após a entrega.

## Situações de Risco:

### Arquivos não criptografados:

**Situação:** os arquivos possuem informações sensíveis e não existe nenhum tipo de criptografia.

**Problema:** qualquer tipo de vazamento pode ser prejudicial.

**Impacto:** exposição das informações dos clientes.

**Mitigação:** implementar mecanismos de criptografia fortes.

### Arquivos em .txt:

**Situação:** todos os arquivos de armazenamento estão no formato `.txt`.

**Problema:** em um sistema de grande porte, esse tipo de armazenamento pode apresentar limitações de desempenho.

**Impacto:** lentidão e insatisfação dos usuários.

**Mitigação:** utilizar um banco de dados SQL.

### Produto fica indisponível depois de entrar no carrinho:

**Situação:** o cliente coloca uma pizza no carrinho e, antes de finalizar a compra, o restaurante marca a pizza como indisponível.

**Problema:** o Carrinho só verifica a disponibilidade na hora de adicionar o produto. Na hora de criar o pedido, o Pedido verifica apenas se o carrinho está vazio.

**Impacto:** o restaurante recebe um pedido com um item que não consegue preparar, e o cliente paga por ele.

**Mitigação:** verificar novamente a disponibilidade de todos os itens na criação do Pedido, lançando `CarrinhoException` se algum deles estiver indisponível.

### Múltiplos acessos conflitantes:

**Situação:** dois atendentes mexem no mesmo pedido, um avançando e outro cancelando.

**Problema:** os métodos `avancar` e `cancelar` verificam o status e só depois registram o novo estado. Entre uma operação e outra, a segunda operação também pode ser executada.

**Impacto:** um pedido pode acabar cancelado mesmo já tendo saído para entrega, deixando o histórico incorreto.

**Mitigação:** implementar um controle de versão no pedido, recusando a segunda alteração com `PedidoException`.

### Arquivos frágeis:

**Situação:** um dos arquivos pode ser corrompido.

**Problema:** perda dos dados armazenados.

**Impacto:** perda de informações importantes do sistema.

**Mitigação:** implementar backups periódicos e utilizar um banco de dados SQL.
