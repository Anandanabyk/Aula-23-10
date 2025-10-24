public class Pedido {
    int idPedido;
    String nomeCliente;
    String item;
    int quantidade;
    double valor;
    String tipo;  // Urgente, Prioritário ou Normal
    Pedido proximo;  // Referência para o próximo pedido na lista

    // Construtor da classe Pedido
    public Pedido(int idPedido, String nomeCliente, String item, int quantidade, double valor, String tipo) {
        this.idPedido = idPedido;
        this.nomeCliente = nomeCliente;
        this.item = item;
        this.quantidade = quantidade;
        this.valor = valor;
        this.tipo = tipo;
        this.proximo = null;
    }
}
