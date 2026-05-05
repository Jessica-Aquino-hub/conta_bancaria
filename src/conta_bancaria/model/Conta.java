package conta_bancaria.model;

import conta_bancaria.util.Cores;

public abstract class Conta { // add o abstract
	private int numero;
	private int agencia;
	private int tipo;
	private String titular;
	private float saldo;
	
	//método construtor 
	public Conta(int numero, int agencia, int tipo, String titular, float saldo) {
		this.numero = numero;
		this.agencia = agencia;
		this.tipo = tipo;
		this.titular = titular;
		this.saldo = saldo;
	}
	//método encapsulamento get/set
	public int getNumero() {
		return numero;
	}
	public void setNumero(int numero) {
		this.numero = numero;
	}
	public int getAgencia() {
		return agencia;
	}
	public void setAgencia(int agencia) {
		this.agencia = agencia;
	}
	public int getTipo() {
		return tipo;
	}
	public void setTipo(int tipo) {
		this.tipo = tipo;
	}
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public float getSaldo() {
		return saldo;
	}
	public void setSaldo(float saldo) {
		this.saldo = saldo;
	}
	
	//métodos auxiliares
	public boolean sacar(float valor) { //deve retornar um valor booleano, foi usado para mandar um valor após o processamento
		if(this.saldo < valor) {
			System.out.println("\n Saldo Insuficiente");
			return false;
		}
		this.saldo = this.saldo - valor;
		return true;
	}
	public void depositar(float valor) {
		this.saldo = this.saldo + valor; 
	}
	public void visualizar() {
		String tipo = "";
		switch (this.tipo) {
		case 1:
			tipo = "Conta Corrente";
			break;
		case 2:
			tipo = "Conta Poupança";
			break;
		}
		
		System.out.println(Cores.TEXT_RED_BRIGHT + "\n\n***********************************************************");
		System.out.println(Cores.TEXT_WHITE + "Dados da Conta:");
		System.out.println(Cores.TEXT_RED_BRIGHT + "***********************************************************");
		System.out.println(Cores.TEXT_WHITE + "Numero da Conta: " + this.numero);
		System.out.println(Cores.TEXT_WHITE + "Agência: " + this.agencia);
		System.out.println(Cores.TEXT_WHITE + "Tipo da Conta: " + tipo);
		System.out.println(Cores.TEXT_WHITE + "Titular: " + this.titular);
		System.out.printf(Cores.TEXT_WHITE + "Saldo: R$ %.2f%n", this.saldo);
		
	}
	

}
