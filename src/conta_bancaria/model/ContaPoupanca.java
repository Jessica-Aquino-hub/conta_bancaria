package conta_bancaria.model;

public class ContaPoupanca extends Conta{
	//Atributos
	
	private int aniversario;
	
	//Método Construtor
	public ContaPoupanca(int numero, int agencia, int tipo, String titular, float saldo, int aniversario) {
		super(numero, agencia, tipo, titular, saldo);
		this.aniversario = aniversario;
	}
	//Método de acesso get/Set
	public int getAniversario() {
		return aniversario;
	}

	public void setAniversario(int aniversario) {
		this.aniversario = aniversario;
	}
	//Polimorfismo de sobrescrita
	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("Aniversário da Conta: " + this.aniversario);	
	}

	
	
}
