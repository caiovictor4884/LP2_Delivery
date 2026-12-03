# Linguagem De Programação 2 - Trabalho Unidade 03 - Sistema de Delivery

Professor: Jefferson Gomes Dutra

Integrantes:

- Caio Victor Fernandes Freire - 20240023590 (35T56)
- João Davi dos Santos Araújo - 20250039243 (35T34)
- Maria Letícia de Moura Silva - 20230069862 (35T56)
- Pedro Melo Arruda - 20240006507 (35T34)

Github: https://github.com/caiovictor4884/LP2_Delivery

Apresentação: T34 Online

## Sobre o Projeto:

Como solicitado pelo professor, o projeto consiste em uma aplicação em java que simula, de forma simplificada - sem banco de dados por exemplo - um delivery de comida. O foco do projeto é implementar os conhecimentos aprendidos em sala de aula (como heranças, polimorfismos e persistência de arquivos, etc) em um cenário análogo ao da realidade.

Foi escolhido um sistema de delivery, pois o mesmo apresenta um nível de complexidade adequado para a disciplina -sendo até usado como exemplo em sala de aula em certos conteúdos - e tem um funcionamento intuitivo, uma vez que todos do grupo estão familiarizados com os rudimentos de um sistema de delivery, por ser algo do “dia a dia”.

## Como Executar:

Pré-requisitos: JDK 8 ou superior e os .java no github.

No terminal: execute:

```
javac *.java
java Main
```

Uma pasta “dados” será gerada automaticamente. O grupo optou por deixá-la ser gerada na Main.java por organização.

Na primeira execução da Main.java é craido 3 usuários: 2 clientes e um restaurante; (ainda existe a opção de criar mais usuários)

Além disso, na primeira execução, dentro da pasta “dados” haverá um cardápio com alguns itens, mais sobre isso em breve.

## Sobre os Arquivos:

### Entidade:

- Classe abstrata para quem usa o sistema: clientes que fazem pedidos, e o restaurante que tem acesso a todo o sistema.
- Garante que o cliente e  restaurante tenham Id, nome, senha e um email para login
- Atributos private para proteção e encapsulamento
- Métodos:
  - getId (concreto): usado pelo SistemaAutenticação e GerenciadorArquivos, para devolver o id, pois precisam checar se o Id bate e gravar ele em um dos .txt, respectivamente.
  - getNome (concreto): devolve o nome. Usado pela main para exibir uma mensagem e pelo Pedido.exibir para gravação.
  - getSenha: (concreto): devolve a senha. Usado pelo login e gravação.
  - getEmail: devolve o email. Usado pelo login checagem de e-mail e gravação.
  - consultarCardapio e verFilaPedidos (abstratos): cada subclasse tem que implementar da sua maneira. Controla o que o cliente vê: apenas itens disponíveis e apenas os pedidos dele. Já o restaurante vẽ todos os produtos e todos os pedidos.

### Cliente:

- Herda de entidade
- Representa quem usa o sistema para fazer uma compra. Coloca itens no carrinho e transforma esse carrinho em pedido.
- Serve de ponto de entrada, mas as outras classes que fazem o trabalho de verdade (validações, busca, cálculo, etc)
- Atributos: id, nome, senha e email. Como entidade garante. Além disso, possui um carrinho que nasce vazio.
- Métodos:
  - consultarCardapio: Método abstrato de entidade, controla o que o cliente tem permissão para ver: apenas produtos disponíveis. obs: não faz validação, só conecta cardápio e carrinho que esses sim fazem as validações.
  - removerDoCarrinho: chama o removerProdduto do carrinho para remover um produto. Lança CarrinhoException se o produto não estiver no carrinho.
  - verCarrinho: chama o carrinhoExibir do carrinho para mostrar os itens do carrinho e o subtotal.
  - verFilaPedidos: chama o fila.consultar_meus_pedidos para ver os próprios pedidos.
  - fazerPedido: Cerne da classe, transforma o carrinho em um pedido. Cria um pedido - checando exceções como carrinho vazio ou pagamento nulo - e calcula o subtotal, o frete e o valor final (subtotal + frete  = valor final). Ao final, cria um novo carrinho vazio para o cliente.

### Restaurante:

- Herda de entidade
- Representa o administrador do sistema: gerencia cardápio e cuida dos pedidos.
- Atributos: nada além dos herdados.
- Métodos:
  - consultarCardapio: Mostra todos os produtos, disponíveis ou não. Método abstrato de entidade. Chama o cardapio.percorrer
  - cadastrarProduto: chama  cardapio.adicionar, a classe cardápio faz as validações de nome e preço e também gera o id. Pode lançar ProdutoException.
  - editarProduto: Chama a cardápio.editar. Abre o menu interativo para editar nome, preço ou disponibilidade.
  - removerProduto: chama cardapio.remover. Remove o produto com base em um id fornecido.
  - verFilaPedidos: chama fila.consultar. Mostra todos os pedidos, em ordem de prioridade. Abrstrato de entidade.
  - pegarProximoPedido: chama fila.pedido. Retira o próximo elemento da fila, se estiver vazia lança FilaVaziaException.
  - avancarPedido: chama pedido.avancar. Passa o estado do pedido para a proxima etapa. Pode lançar PedidoException.
  - cancelarPedido: caham pedido.cancelar e dedpois fila.remover. Chama o pedido.cancelar pois só esse lança a exceção, logo só remove se o cancelamento for permitido. Não é permitido cancelar se o pedido estiver a caminho, entregue ou cancelado. Se não puder cancelar mantém o fluxo normal do pedido.

### Produto:

- Representa um item do cardápio
- Atributos: todos privados: id, nome, preço e disponível
- Uso de bigdecimal para evitar imprecisão.
- Validação nos setters e contrutor: não permite nome vazio ou preço menor ou igual a 0. Todo produto nasce disponível.
- Métodos:
  - validarNome e validarPreço: reaproveitado pelo construtor e setters
  - getId, getNome  getPreco, isDisponivel: leitura
  - setNome e setPreco: validar e alterar informações do produto. O restaurante utiliza.
  - tornarDisponivel: muda a disponibilidade
  - exibir: imprime o produo ( [id] nome - R$ preco (status))

### Cardápio:

- Guarda a lista de produtos e é o único que cria, busca, edita e remove produtos (facilita bastante)
- Tem as regras de nome único e geração de id
- Atributos: lista dos produtos e proximoId (controla os idds para não haver repetição)
- Métodos:
  - adicionar: cria o Produto (que valida), recusa nome repetido, incrementa o id só depois de passar pela validação e aplica a disponibilidade. Lança ProdutoException.
  - getProdutos: devolve uma cópia da lista (encapsulamento). Usado na gravação.
  - restaurar: recoloca um produto vindo do arquivo com o mesmo id e atualiza proximoId para maior id + 1. Usado no carregamento.
  - buscarPorNome: procura produto pelo nome. Devolve null se não achar. Usado pelo cliente e na checagem de nome repetido.
  - buscarPorId: procura pelo id. Devolve null se não achar. Usado pelo restaurante para editar e remover.
  - remover: pede um id no terminal e remove o produto.
  - percorrer: mostra todos os produtos (visão do restaurante).
  - percorrerDisponiveis: mostra só os disponíveis (visão do cliente).
  - editar: pede o id e abre um menu para editar nome, preço ou disponibilidade. Não deixa trocar para um nome já usado por outro produto e aceita vírgula no preço.

### Carrinho:

- Lista de produtos que o cliente pretende comprar. Mínimo de 1 e máximo de 3.
- Regras de pode estar no carrinho estão no próprio carrinho.
- Atributos: limite (estabelecido para 3) e a lista de produtos.
- Limite conta itens, não produtos diferentes.
- Métoddos:
  - adicionarProduto: valida se o produto existe, se está disponível e se o carrinho tem menos de 3 itens. Lança CarrinhoException.
  - removerProduto: remove pelo nome. Lança CarrinhoException se não estiver no carrinho.
  - calcularSubtotal: soma os preços com BigDecimal.
  - validarLimite: lança CarrinhoException se o carrinho estiver vazio. Usado pelo Pedido.
  - getProdutos: devolve uma cópia da lista.
  - exibir: mostra o carrinho, os itens e o subtotal

### Pedido:

- Classe mais importante, junta tudo: cliente, carrinho, entrega, pagamento e statuspedido.
- Classe com estado dinâmico, que muda apenas por avançar e cancelar, nunca por setter.
- Valor final é calculado uma vez só, na criação do pedido.
- Atributos: proximoID (controlador de id), id, cliente, carrinho, entrega, pagamento, status, subtotal, frete e valorFinal
- Métodos:
  - getId, getStatus, getCliente, getEntrega, getPagamento: leitura (os dois últimos para gravação).
  - getProdutos: devolve uma cópia dos produtos do carrinho. Usado na gravação.
  - restaurar (static): refaz o pedido vindo do arquivo com o mesmo id e status. Guarda e restaura o contador de ids, pois o construtor já consome um.
  - avancar: preparação, aguardando entregador, a caminho e entregue. uma etapa por vez. Lança PedidoException se já entregue ou cancelado.
  - cancelar: só permite antes de sair para entrega. Lança PedidoException se estiver a caminho, entregue ou cancelado.
  - compareTo: define quem sai primeiro na fila. Menor prioridade da entrega (turbo) vai na frente; em caso de empate vai o de menor id.
  - exibir: imprime o recibo com itens, entrega, subtotal, frete, pagamento e total.

### StatusPedido:

- Enum com os estados do pedido: preparação, aguardando_entregador, a_caminho, entregue e cancelado.

### FilaPedidos:

- Fila dos pedidos do restaurante, com prioridade (turbo antes de comum).
- Usa PriorityQueue, que ordena pelo compareTo do Pedido. A fila não conhece a regra de prioridade: só pergunta ao pedido.
- A PriorityQueue não é percorrida em ordem, então para exibir é feita uma cópia e ordenada.
- Atributo: a PriorityQueue de pedidos.
- Métodos:
  - adicionar: coloca o pedido na fila.
  - remover: remove um pedido específico (usado ao cancelar). Devolve booleano.
  - proximo: retira e devolve o primeiro. Lança FilaVaziaException se vazia.
  - verProximo: só espia o primeiro, sem retirar. Devolve null se vazia.
  - buscarPorId: procura um pedido pelo id. Devolve null se não achar. Usado pelo restaurante para avançar e cancelar.
  - getPedidos: devolve uma cópia em lista. Usado na gravação.
  - tamanho: quantidade de pedidos.
  - consultar: mostra todos os pedidos em ordem de prioridade (visão do restaurante).
  - consultar_meus_pedidos: mostra só os pedidos de um cliente (visão do cliente).

### Entrega:

- Classe abstrata para as entregas. Muda o cálculo do frete e prioridade.
- Polimorfismo: o Pedido só chama os métodos abstratos, sem saber qual é o tipo.
- Métodos abstratos:
  - calcularFrete: recebe o subtotal e devolve o frete.
  - getPrioridade: menor número, maior prioridade.
  - getTempoEstimadoMin: tempo estimado em minutos.
  - getTipo: nome do tipo, para exibição.

### EntregaComum:

- Herda de Entrega
- Entrega Padrão
- Atributos próprios:  frete fixo em 8 reais, mas gratis se for acima  ou igual a 60
- Métodos:
  - calcularFrete: R$ 8,00, mas zero se o subtotal for igual ou maior que R$ 60,00.
  - getPrioridade: 2.
  - getTempoEstimadoMin: 60.
  - getTipo: "Comum".

### EntregaTubro:

- Herda de entraga
- Entrega de prioridade maior, mais cara e nunca grátis.
- Atributos: Frete base 8 + taxa turbo de 7
- Métodos:
  - calcularFrete: sempre R$ 15,00 (base + taxa).
  - getPrioridade: 1 (vai na frente).
  - getTempoEstimadoMin: 20.
  - getTipo: "Turbo".

### Pagamento:

- Classe abstrata para as formas de pagamento. Cada uma transforma o total (subtotal + frete) no valor final de um jeito.
- Métodos abstratos:
  - calcularValorFinal: recebe o total e devolve o que o cliente paga de verdade.
  - getTipo: nome da forma de pagamento, para exibição.

### Pix:

- Herda de Pagamento.
- Atributo próprio: desconto de 5%.
- Métodos:
  - calcularValorFinal: total menos 5%, arredondado para 2 casas (half_up).
  - getTipo: "Pix".

### Cartao:

- Herda de Pagamento. Parcela em até 3 vezes, com 2% de juros por parcela adicional (1x = 0%, 2x = 2%, 3x = 4%).
- Atributos próprios: parcelas, máximo de 3 parcelas e 2% de juros por parcela
- Métodos:
  - Construtor: valida que as parcelas estão entre 1 e 3. Lança PagamentoException, não existe cartão com parcelas inválidas.
  - calcularValorFinal: total mais juros, arredondado para 2 casas.
  - getTipo: "Cartão em Nx".
  - getParcelas: devolve o número de parcelas. Existe para a gravação.

### SistemaAutenticacao:

- Serviço de login e cadastro. Trabalha sobre a lista de Entidade, a mesma que é gravada em arquivo.
- Tira o código de autenticação do Main e das entidades.
- O cadastro só cria Cliente: conta de restaurante não pode ser criada por qualquer pessoa (autorização).
- Atributo: cadastroUsuarios (lista de Entidade).
- Métodos:
  - Construtor: recebe e guarda a lista de usuários.
  - emailExiste (private): varre a lista procurando o e-mail. Usado no login e no cadastro.
  - usuario_login: pede o e-mail em loop até ter formato válido e existir, depois a senha em loop até acertar. Devolve a Entidade logada; o Main usa instanceof para abrir o menu certo.
  - cadastrar_cliente: pede nome, e-mail (formato válido e não repetido) e senha (mínimo 8 caracteres, ao menos uma letra e um número, sem espaços). Sorteia um id de 1 a 100000 que não colida com os existentes, cria o Cliente e adiciona à lista.

### GerenciadorArquivos:

- Camada de persistência (métodos static). Grava e carrega três arquivos na pasta dados: usuarios.txt, cardapio.txt e pedidos.txt.
- Uma linha por registro, campos separados por ";".
- Se o arquivo não existe, carregar devolve lista vazia (para não dar erro na 1 execução). Se uma linha estiver corrompida, a exceção informa arquivo e linha.
- Os itens do pedido guardam nome e preço da hora da compra.
- Métodos:
  - salvarTudo: chama os três salvar.
  - salvarUsuarios: grava tipo;id;nome;senha;email (tipo cliente  ou restaurante, descoberto com instanceof).
  - salvarCardapio: grava id; nome; preco; disponivel.
  - salvarPedidos: grava id; idCliente; status ;entrega; pagamento; parcelas;qtdItens e, para cada item, idProduto;nome;preco.
  - carregarUsuarios: lê e recria Cliente ou Restaurante conforme o tipo.
  - carregarCardapio: lê e chama cardapio.restaurar.
  - carregarPedidos: lê e recria cada pedido com Pedido.restaurar. Precisa da lista de usuários para achar o Cliente pelo id.
  - buscarCliente (private): acha o Cliente pelo id; o pedido precisa apontar para o mesmo objeto da lista.
  - limpar (private): troca ";" por "," para não quebrar a separação dos campos.
  - gravar (private): cria a pasta dados e escreve as linhas. IOException vira PersistenciaException.
  - ler (private): lê todas as linhas do arquivo (lista vazia se não existir).

### Excecoes:

- Reúne as 6 exceções personalizadas, todas checked (obrigam o tratamento). As mensagens ficam na classe responsável pelo erro.
- CarrinhoException: produto inexistente ou indisponível, carrinho cheio, produto fora do carrinho, carrinho vazio.
- PagamentoException: pedido sem pagamento, parcelas fora de 1 a 3.
- PedidoException: avançar pedido entregue ou cancelado; cancelar pedido a caminho, entregue ou já cancelado.
- FilaVaziaException: retirar pedido de fila vazia.
- ProdutoException: nome vazio, preço inválido, nome repetido.
- PersistenciaException: falha ao gravar ou ler arquivos, ou linha corrompida.

### Main:

- Ponto de entrada e interface de terminal. Não tem regra de negócio: lê opções e chama as classes.
- Ao iniciar, carrega usuários, cardápio e pedidos. Se não havia usuários, cria 2 clientes, 1 restaurante e um cardápio inicial.
- Menu inicial: cadastrar, login e sair. No login, instanceof decide entre o menu do cliente e o do restaurante.
- Depois de cada ação, grava os três arquivos.
- Métodos:
  - salvar: chama GerenciadorArquivos.salvarTudo e trata PersistenciaException.
  - main: fluxo descrito acima.
- O bloco de testes comentado no final exercita todas as regras sem usar o menu.



## Regras não impmenetadas:

- controle de estoque dos produtos
- Horário de funcionamento do restaurante
- Valor mínimo para fazer um pedido
- Cliente cancelar o próprio pedido
- Endereço do cliente e frete calculado pela distância
- Cupons de desconto
- Entregador como classe, ligado ao pedido (hoje "aguardando entregador" é só um status)
- Avaliação do pedido depois da entrega

## Situações de Risco:

### Arquivos não criptografados:

- situação: os arquivos tem informações sensiveis e não existe nenhum tipo de criptografia
- Problema: qualquer tipo de vazamento pode ser fatal.
- Impacto: vazar informações dos clientes::
- Mitigação: Implementar cripografias fortes.

### Arquivos em .txt:

- Situação: todos os arquivos de gravações estão em txt
- problema: em um sistema grade fica muito lento
- Impacto: insatisfação do usuario
- Mitigação: utilizar um bando de dados sql

### Produto fica indisponível depois de entrar no carrinho

- Situação: o cliente coloca a pizza no carrinho e, antes de finalizar, o restaurante marca a pizza como indisponível.
- Problema: o Carrinho só confere a disponibilidade na hora de adicionar. Na hora de criar o pedido, o Pedido só confere se o carrinho está vazio.
- Impacto: o restaurante recebe um pedido com um item que não consegue preparar, e o cliente paga por ele.
- Mitigação: conferir a disponibilidade de todos os itens de novo na criação do Pedido, lançando CarrinhoException se algum estiver indisponível.

### Multiplos acessos conflitantes:

- Situação: 2 atendees mexem no mesmo pedindo, um avançando outro cancelando
- problema: avancar e cancelar conferem o status e só depois gravam o novo. Entre uma coisa e outra, a outra operação pode passar.
- Impacto: um pedido pode ficar cancelado mesmo já tendo saído para a entrega, e o histórico fica errado.
- Mitigação: controle de versão no pedido, recusando a segunda alteração com PedidoException.

### Arquivos frageis:

- Situação: se um arquivo for corrompido?
- Problema: dados peridos
- Impacto: Perde todos os dados valiosos
- mitigação: backups (sql)