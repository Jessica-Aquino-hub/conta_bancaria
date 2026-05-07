package conta_bancaria;

import java.util.InputMismatchException;
import java.util.Scanner;

import conta_bancaria.controller.ContaController;
import conta_bancaria.model.Conta;
import conta_bancaria.model.ContaCorrente;
import conta_bancaria.model.ContaPoupanca;
//import conta_bancaria.model.ContaCorrente;
//import conta_bancaria.model.ContaPoupanca;
import conta_bancaria.util.Cores;

public class Menu {

	private static final Scanner leia = new Scanner(System.in);
	private static final ContaController contaController = new ContaController();

	public static void main(String[] args) {

		criarContasTeste();

		int opcao;

		while (true) {
			System.out.println(Cores.TEXT_YELLOW + Cores.ANSI_BLACK_BACKGROUND
					+ "*****************************************************");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("                BANCO DO BRAZIL COM Z                ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Criar Conta                          ");
			System.out.println("            2 - Listar todas as Contas               ");
			System.out.println("            3 - Buscar Conta por Numero              ");
			System.out.println("            4 - Atualizar Dados da Conta             ");
			System.out.println("            5 - Apagar Conta                         ");
			System.out.println("            6 - Sacar                                ");
			System.out.println("            7 - Depositar                            ");
			System.out.println("            8 - Transferir valores entre Contas      ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     ");

			try { // try-catch
				opcao = leia.nextInt();
				leia.nextLine();
			} catch (InputMismatchException e) {
				opcao = -1;
				System.out.println("\nDigite um número inteiro!");
			}

			if (opcao == 0) {
				System.out.println(Cores.TEXT_WHITE_BOLD + "\nBanco do Brazil com Z - O seu Futuro começa aqui!");
				sobre();
				leia.close();
				System.exit(0);
			}

			switch (opcao) {
			case 1:
				System.out.println(Cores.TEXT_WHITE + "Criar Conta\n\n");
				cadastrarConta();

				keyPress();
				break;
			case 2:
				System.out.println(Cores.TEXT_WHITE + "Listar todas as Contas\n\n");

				listarContas();

				keyPress();
				break;
			case 3:
				System.out.println(Cores.TEXT_WHITE + "Consultar dados da Conta - por número\n\n");

				procurarContaPorNumero();
				keyPress();
				break;
			case 4:
				System.out.println(Cores.TEXT_WHITE + "Atualizar dados da Conta\n\n");

				atualizarConta();
				keyPress();
				break;
			case 5:
				System.out.println(Cores.TEXT_WHITE + "Apagar a Conta\n\n");
				
				deletarConta();
				keyPress();
				break;
			case 6:
				System.out.println(Cores.TEXT_WHITE + "Saque\n\n");
				
				sacar();
				keyPress();
				break;
			case 7:
				System.out.println(Cores.TEXT_WHITE + "Depósito\n\n");
				
				depositar();
				keyPress();
				break;
			case 8:
				System.out.println(Cores.TEXT_WHITE + "Transferência entre Contas\n\n");
				
				transferir();
				keyPress();
				break;
			default:
				System.out.println(Cores.TEXT_RED_BOLD + "\nOpção Inválida!\n" + Cores.TEXT_RESET);
				keyPress();
				break;
			}
		}
	}

	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: Jessica Aquino ");
		System.out.println("Generation Brasil - jessicaaquino.cedesp@gmail.com");
		System.out.println("https://github.com/Jessica-Aquino-hub");
		System.out.println("*********************************************************");
	}

	private static void listarContas() {
		contaController.listarTodas();
	}

	private static void cadastrarConta() {
		System.out.println("Digite o número daa Agência: ");
		int agencia = leia.nextInt();

		System.out.println("Digite o nome do Titular: ");
		leia.skip("\\R"); // evita de ficar ausente o valor| utilizado pos valor numerico
		String titular = leia.nextLine();

		System.out.println("Digite o tipo da conta (1 - CC | 2 - CP): ");
		int tipo = leia.nextInt();

		System.out.println("Digite o Saldo inicial da conta: ");
		float saldo = leia.nextFloat();

		switch (tipo) {
		case 1 -> { // lambda || com o lambda não tem problemas de break
			System.out.println("Digite o Limite da conta: ");
			float limite = leia.nextFloat();
			contaController
					.cadastrar(new ContaCorrente(contaController.gerarNumero(), agencia, tipo, titular, saldo, limite));

		}
		case 2 -> {
			System.out.println("Digite o dia do anivesário da conta: ");
			int aniversario = leia.nextInt();
			contaController.cadastrar(
					new ContaPoupanca(contaController.gerarNumero(), agencia, tipo, titular, saldo, aniversario)); // instaciamento
																													// de
																													// objeto
		}
		default -> System.out.println(Cores.TEXT_RED_BOLD + "Tipo de conta inválido! " + Cores.TEXT_RESET);
		}
	}

	private static void criarContasTeste() { // método que gera informação para teste
		contaController.cadastrar(
				new ContaCorrente(contaController.gerarNumero(), 123, 1, "João da Silva", 1000.00f, 100.00f));
		contaController.cadastrar(
				new ContaCorrente(contaController.gerarNumero(), 456, 1, "Maria dos Santos", 2000.00f, 200.00f));
		contaController
				.cadastrar(new ContaPoupanca(contaController.gerarNumero(), 789, 2, "Mariana Mernadez", 10000.00f, 12));
		contaController.cadastrar(
				new ContaPoupanca(contaController.gerarNumero(), 123, 2, "Giovanna Giunchetti", 8000.00f, 23));
	}

	private static void procurarContaPorNumero() {
		System.out.println("Digire o número da conta: ");
		int numero = leia.nextInt();
		leia.nextLine(); // buffer

		contaController.procurarPorNumero(numero);
	}
	private static void atualizarConta(){
		System.out.print("Digite o número da conta: ");
		int numero = leia.nextInt();
		leia.nextLine();

		Conta conta = contaController.buscarNaCollection(numero);
		if (conta != null) {
			
			int agencia = conta.getAgencia();
			String titular = conta.getTitular();
			float saldo = conta.getSaldo();
			int tipo = conta.getTipo();

			System.out.printf("Agência atual: %d\nNova Agência (pressione ENTER para manter):", agencia);
			String entrada = leia.nextLine();
			agencia = entrada.isEmpty() ? agencia : Integer.parseInt(entrada);

			System.out.printf("Titular atual: %s\nNovo Titular (pressione ENTER para manter):", titular);
			entrada = leia.nextLine();
			titular = entrada.isEmpty() ? titular : entrada;

			System.out.printf("Saldo atual: R$ %.2f\nNovo Limite (pressione ENTER para manter):", saldo);
			entrada = leia.nextLine();
			saldo = entrada.isEmpty() ? saldo : Float.parseFloat(entrada.replace(',', '.'));

			switch (tipo) {
			case 1 -> {

				float limite = ((ContaCorrente) conta).getLimite(); // Casting - Conversão de tipos, converte um tipo de dado para outro podendo o uso da mesma variaveis em contextos diferente 

				System.out.printf("Limite atual: R$ %.2f\nNovo Limite (pressione ENTER para manter):", limite);
				entrada = leia.nextLine();
				limite = entrada.isEmpty() ? limite : Float.parseFloat(entrada.replace(',', '.')); //operador Ternário - Forma compacta de escrever condicionais simples no java| apenas duas possibilidade true e false

				contaController.atualizar(new ContaCorrente(numero, agencia, tipo, titular, saldo, limite));
			}
			case 2 -> {
				int aniversario = ((ContaPoupanca)conta).getAniversario();

				System.out.printf("Aniversário atual: %d\nNovo Anivesário (pressione ENTER para manter):", aniversario);
				entrada = leia.nextLine();
				aniversario = entrada.isEmpty() ? aniversario : Integer.parseInt(entrada); //ParseInt Converte String para int
				
				contaController.atualizar(new ContaPoupanca(numero, agencia, tipo , titular, saldo, aniversario));
			}
			default -> System.out.println(Cores.TEXT_RED_BOLD + " Tipo de conta inválido!" + Cores.TEXT_RESET );

			}
			
		} else {
			System.out.printf("\nA conta número %d não foi encontrada! \n", numero);
		}
	}
	private static void deletarConta() {
		System.out.print("Digite o número da conta: ");
		int numero = leia.nextInt();
		leia.nextLine();
		
		System.out.print("\nTem certeza que deseja excluir esta conta? (S/N): ");
		String confimacao = leia.nextLine();
		if(confimacao.equalsIgnoreCase("S")) { //utiliza o equalsIgnoreCase caso o usuario digitar em minuscula/maiuscula
			contaController.deletar(numero);
		} else {
			System.out.println("\nOperação cancelada.");
		}
	}
	private static void sacar() {
		System.out.print("Digite o número da conta: ");
		int numero = leia.nextInt();
		
		System.out.print("Digite o valor do saque: ");
		float valor = leia.nextFloat();
		
		contaController.sacar(numero,valor); //recebe o argumento o numero da conta e o valor do saque
	}
	private static void depositar(){
		System.out.print("Digite o número da conta: ");
		int numero = leia.nextInt();
		
		System.out.print("Digite o valor do depósito: ");
		float valor = leia.nextFloat();
		
		contaController.depositar(numero, valor);
	}
	private static void transferir() {
		System.out.print("Digite o número da conta de origem: ");
		int numeroOrigem = leia.nextInt();
		
		System.out.print("Digite o número da conta de destino: ");
		int numeroDestino = leia.nextInt();
		
		System.out.print("Digite o valor da trasferência: ");
		float valor = leia.nextFloat();
		
		contaController.transferir(numeroOrigem, numeroDestino, valor);
		
		
	}
	public static void keyPress() {
		System.out.println(Cores.TEXT_RESET + "\n\nPressione Enter para Continuar...");
		leia.nextLine();
	}

}
