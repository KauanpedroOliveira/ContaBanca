package projetoBanco;

public class TesteOperacoes {
	public static void main(String[] args) {
		// Conta inicial: R$ 100 de saldo, R$ 200 de limite
		ContaBancaria minhaConta = new ContaBancaria(100.00, 200.00);

		System.out.println(
				"--- 🏦 Saldo Inicial: R$ " + String.format("%.2f", minhaConta.getSaldo()) + " (Limite R$ 200.00) ---");

		// Instanciando as classes de operação
		OperacaoBancaria depositar = new Deposito();
		OperacaoBancaria sacar = new Sacar();

		// --- 1. Teste de Depósito Válido ---
		try {
			System.out.println("\n[Ação: Depositar R$ 500.00]");
			depositar.executar(minhaConta, 500.00);
		} catch (ContaException e) {
			System.err.println("❌ Erro no Depósito: " + e.getMessage());
		}

		// --- 2. Teste de Saque Válido --- (Saldo agora: R$ 600.00)
		try {
			System.out.println("\n[Ação: Sacar R$ 400.00]");
			sacar.executar(minhaConta, 400.00);
		} catch (ContaException e) {
			System.err.println("❌ Erro no Saque: " + e.getMessage());
		}

		// --- 3. Teste de Saque Inválido (Valor Máximo) ---
		try {
			System.out.println("\n[Ação: Sacar R$ 500.01]");
			sacar.executar(minhaConta, 500.01);
		} catch (ContaException e) {
			System.err.println("❌ Erro no Saque: " + e.getMessage());
		}

		// --- 4. Teste de Depósito Inválido (Valor Máximo) ---
		try {
			System.out.println("\n[Ação: Depositar R$ 1000.01]");
			depositar.executar(minhaConta, 1000.01);
		} catch (ContaException e) {
			System.err.println("❌ Erro no Depósito: " + e.getMessage());
		}

		// --- 5. Teste de Saque Válido (Usando o limite) --- (Saldo atual: R$ 200.00)
		try {
			System.out.println("\n[Ação: Sacar R$ 350.00 (Usando limite)]");
			sacar.executar(minhaConta, 350.00); // Saldo final: -150.00 (OK, limite é -200.00)
		} catch (ContaException e) {
			System.err.println("❌ Erro no Saque: " + e.getMessage());
		}

		System.out.println("\n--- Saldo Final da Conta: R$ " + String.format("%.2f", minhaConta.getSaldo()) + " ---");
	}
}
