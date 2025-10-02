package atividade5;

public class SistemaPrincipal {

	public static void main(String[] args) {
		ClientePF c1 = new ClientePF("Julia", "ju2025@gmail.com");

		Pedido carrinho1 = new Pedido(c1);
		
		carrinho1.addItem(new ItemPedido("Mouse", 50.0, 2));
		carrinho1.addItem(new ItemPedido("MousePad", 25.0, 2));
		carrinho1.addItem(new ItemPedido("Mouse", 50.0, 2));
		carrinho1.addItem(new ItemPedido("Monitor", 450.0, 4));
		carrinho1.addItem(new ItemPedido("Monitor", 450.0, 4));
		carrinho1.addItem(new ItemPedido("Monitor", 450.0, 4));
		
		carrinho1.setMetodoPagamento(new PagamentoCartaoCredito());
		carrinho1.exibirCarrinho();
		carrinho1.getMetodoPagamento().processarPagamento(carrinho1.calcularTotal());

		Pedido carrinho2 = new Pedido(c1);
		
		carrinho2.addItem(new ItemPedido("Mouse", 50.0, 2));
		carrinho2.addItem(new ItemPedido("MousePad", 25.0, 2));
		carrinho2.addItem(new ItemPedido("MousePad", 25.0, 2));
		carrinho2.addItem(new ItemPedido("Teclado", 100.00, 3));
		carrinho2.exibirCarrinho();
		
		carrinho2.setMetodoPagamento(new PagamentoCartaoCredito());
		carrinho2.getMetodoPagamento().processarPagamento(carrinho2.calcularTotal());
	}
}
