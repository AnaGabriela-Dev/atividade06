package atividade5;

public class Produto {
	protected String nome;
	protected double preco;
	protected int estoque;
	protected String id;
	protected String descricao;
	
	public Produto(String nome, double preco) {
		this.nome = nome;
		this.preco = preco;
	}
	
	public void addEstoque(int valor) {
		this.estoque += valor;
	}
	
	// === GET & SET ====
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getNome() {
		return this.nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public int getEstoque() {
		return estoque;
	}

	public void setEstoque(int estoque) {
		this.estoque = estoque;
	}
}
