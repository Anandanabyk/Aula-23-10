public class Main {
    public static void main(String[] args) {
        ListaPedidos lista = new ListaPedidos();

        // Criando pedidos
        Pedido pedido1 = new Pedido(1, "João", "Hamburguer", 2, 20.0, "Urgente");
        Pedido pedido2 = new Pedido(2, "Maria", "Pizza", 1, 25.0, "Normal");
        Pedido pedido3 = new Pedido(3, "Pedro", "Refrigerante", 3, 15.0, "Prioritário");
        
        // Inserindo pedidos
        lista.inserirPedido(pedido1);
        lista.inserirPedido(pedido2);
        lista.inserirPedido(pedido3);

        // Imprimir lista de pedidos
        System.out.println("Lista de Pedidos:");
        lista.imprimirLista();

        // Buscar pedido por ID
        Pedido pedidoBuscado = lista.buscarPedidoPorId(2);
        if (pedidoBuscado != null) {
            System.out.println("\nPedido encontrado: " + pedidoBuscado.nomeCliente);
        } else {
            System.out.println("\nPedido não encontrado.");
        }

        // Remover pedido por ID
        lista.removerPedido(2);
        System.out.println("\nLista após remover o pedido com ID 2:");
        lista.imprimirLista();

        // Buscar pedido por posição
        Pedido pedidoPorPosicao = lista.buscarPedidoPorPosicao(1);
        if (pedidoPorPosicao != null) {
            System.out.println("\nPedido encontrado na posição 1: " + pedidoPorPosicao.nomeCliente);
        } else {
            System.out.println("\nPedido não encontrado na posição 1.");
        }

        // Imprimir tamanho da lista
        System.out.println("\nTamanho da lista: " + lista.tamanho());
    }
}
