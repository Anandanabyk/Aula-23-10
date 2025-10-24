public class ListaPedidos {
    Pedido cabeça;  // Início da lista

    // Construtor da lista
    public ListaPedidos() {
        this.cabeça = null;
    }

    // 1. Inserir pedido (início, fim ou mediana)
    public void inserirPedido(Pedido novoPedido) {
        if (novoPedido.tipo.equals("Urgente")) {
            // Inserir no início
            novoPedido.proximo = cabeça;
            cabeça = novoPedido;
        } else if (novoPedido.tipo.equals("Prioritário")) {
            // Inserir na posição mediana
            if (cabeça == null || cabeça.proximo == null) {
                novoPedido.proximo = cabeça;
                cabeça = novoPedido;
            } else {
                Pedido atual = cabeça;
                int tamanho = 0;
                while (atual != null) {
                    tamanho++;
                    atual = atual.proximo;
                }
                int posicaoMediana = tamanho / 2;
                atual = cabeça;
                for (int i = 1; i < posicaoMediana; i++) {
                    atual = atual.proximo;
                }
                novoPedido.proximo = atual.proximo;
                atual.proximo = novoPedido;
            }
        } else {
            // Inserir no fim (Pedido Normal)
            if (cabeça == null) {
                cabeça = novoPedido;
            } else {
                Pedido atual = cabeça;
                while (atual.proximo != null) {
                    atual = atual.proximo;
                }
                atual.proximo = novoPedido;
            }
        }
    }

    // 2. Remover pedido (início, fim ou específico)
    public void removerPedido(int idPedido) {
        if (cabeça == null) {
            System.out.println("A lista está vazia.");
            return;
        }

        // Remover o primeiro pedido (atendido)
        if (cabeça.idPedido == idPedido) {
            cabeça = cabeça.proximo;
            return;
        }

        // Remover um pedido específico no meio ou no fim
        Pedido atual = cabeça;
        while (atual.proximo != null && atual.proximo.idPedido != idPedido) {
            atual = atual.proximo;
        }

        if (atual.proximo == null) {
            System.out.println("Pedido não encontrado.");
        } else {
            atual.proximo = atual.proximo.proximo;
        }
    }

    // 3. Buscar pedido por id_pedido ou posição
    public Pedido buscarPedidoPorId(int idPedido) {
        Pedido atual = cabeça;
        while (atual != null) {
            if (atual.idPedido == idPedido) {
                return atual;
            }
            atual = atual.proximo;
        }
        return null;
    }

    public Pedido buscarPedidoPorPosicao(int posicao) {
        int contador = 0;
        Pedido atual = cabeça;
        while (atual != null) {
            if (contador == posicao) {
                return atual;
            }
            contador++;
            atual = atual.proximo;
        }
        return null;
    }

    // 4. Imprimir lista de pedidos em ordem de atendimento
    public void imprimirLista() {
        Pedido atual = cabeça;
        while (atual != null) {
            System.out.println("ID Pedido: " + atual.idPedido + ", Cliente: " + atual.nomeCliente + ", Item: " + atual.item + ", Tipo: " + atual.tipo);
            atual = atual.proximo;
        }
    }

    // 5. Funções utilitárias
    public int tamanho() {
        int tamanho = 0;
        Pedido atual = cabeça;
        while (atual != null) {
            tamanho++;
            atual = atual.proximo;
        }
        return tamanho;
    }

    public boolean estaVazia() {
        return cabeça == null;
    }

    public Pedido obterCabeça() {
        return cabeça;
    }

    public Pedido obterCauda() {
        Pedido atual = cabeça;
        if (atual == null) return null;
        while (atual.proximo != null) {
            atual = atual.proximo;
        }
        return atual;
    }
}
