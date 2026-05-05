package conta_bancaria.model;

public class ContaCorrente extends Conta {
	private float limite;
	
	//método construtor 
	public ContaCorrente(int numero, int agencia, int tipo, String titular, float saldo, float limite) {
		super(numero, agencia, tipo, titular, saldo); 
		this.limite =limite;
	}
	//método de acesso get/set
	public float getLimite() {
		return limite;
	}

	public void setLimite(float limite) {
		this.limite = limite;
	}
	@Override
	public boolean sacar(float valor) {
		if(this.getSaldo() + this.getLimite() < valor) {
			System.out.println("\n Saldo Insuficiente!");
			return false;
		}
		this.setSaldo(this.getSaldo()-valor); //atualiza o valor do saldo com set
		return true;
	}
	@Override // polimorfismo de sobrescrita 
	public void visualizar() {
		super.visualizar();
		System.out.printf("Limite: R$ %.2f%n", this.limite);
	}
	
}
