package projetoBanco;

public interface OperacaoBancaria {
	void executar(ContaBancaria conta, double valor) throws ContaException;
}
