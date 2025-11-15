package projetoBanco;

public class ContaBancaria {
 private double saldo; // 0/1000
 private double limite; // 0/1000
 
 
 public ContaBancaria(double valorSaldo, double valorLimite) {
	 this.saldo = valorSaldo;
	 this.limite = valorLimite;
 }
 
//Métodos getters (inalterados)
public double getSaldo() { return saldo; }
protected double getLimite() {return limite;}
public double getSaldoComLimite() {return saldo + limite;}
	
//Deve decrementar o valor do saque da Conta. Retorna "true" caso 
//a operação tenha sido bem sucedida, ou seja, a conta possui este valor (lembre-se de considerar o limite).

public boolean sacar(double valor) throws ContaException{      
	if(valor >500.00){
	throw new ContaException("Não é permitido sacar valores superiores a R$ 500,00.");
	}
	if (getSaldoComLimite() - valor < 0) {
		throw new ContaException("Saldo insuficiente para o saque, considere o limite.");
	}
	saldo -= valor;
	return true;
	}

// Depositar continua lançando a exceção
public void deepositar(double valor) throws ContaException{
if (valor > 1000.00) {
	throw new ContaException("Não é permitido depositar valores superiores a R$ 1.000,00.");
}
saldo += valor;
}

}

