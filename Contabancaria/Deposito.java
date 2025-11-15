package projetoBanco;

public class Deposito implements OperacaoBancaria {

	public void executar(ContaBancaria conta, double valor) throws ContaException {
		conta.deepositar(valor);
		System.out.printf(" Deposito de R$ %.2f realizado. Novo saldo: R$ %.2f\n", valor, conta.getSaldo());
	}
}
