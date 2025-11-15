package projetoBanco;

public class Sacar implements OperacaoBancaria {
	public void executar(ContaBancaria conta, double valor) throws ContaException {
		boolean sucesso = conta.sacar(valor);
		if (sucesso) {
			System.out.printf(" Saque de R$ %.2f realizado. Novo Saldo: R$ %.2f\n", valor, conta.getSaldo());
		}
	}

}
