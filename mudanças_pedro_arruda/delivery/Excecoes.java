// todas as exceções tão aqui
//mensagens tão nas entidades responsaveis pelas exceçoes

// erro no caarrinho (cheio, vazio, indiponível/inexistente)
class CarrinhoException extends Exception {
    public CarrinhoException(String mensagem) {
        super(mensagem);
    }
}

// erro no pagamento (parcelas invalida, forma de pagamento faltando, etc)
class PagamentoException extends Exception {
    public PagamentoException(String mensagem) {
        super(mensagem);
    }
}

// erro nos estados do pedido (cancelar pedido entregue, avançar pedido que ja foi entregue)
class PedidoException extends Exception {
    public PedidoException(String mensagem) {
        super(mensagem);
    }
}

//tentar puxar pedido de fila vazia
class FilaVaziaException extends Exception {
    public FilaVaziaException(String mensagem) {
        super(mensagem);
    }
}

// erro no produto (nome vazio, preço invalido)
class ProdutoException extends Exception {
    public ProdutoException(String mensagem) {
        super(mensagem);
    }
}

// erro ao gravar ou carregar os arquivos
class PersistenciaException extends Exception {
    public PersistenciaException(String mensagem) {
        super(mensagem);
    }
}