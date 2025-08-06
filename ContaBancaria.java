package contaEX;

public class ContaBancaria {

	private double saldo;
	
	
	public ContaBancaria(double saldo) {
		this.saldo = saldo;	
		}
	
	public ContaBancaria() {
	}

	public void depositar(double deposito) {
	    saldo += deposito;
	}	
	public void sacar(double saque) {
	    if (saldo>= saque) {
				saldo = saldo - saque;
				System.out.println("seu saldo atual é: " + saldo);
			}
			else {
				System.out.println("Saldo insuficiente");
			}
	}

	public double getSaldo() {
		return saldo;
	}
	
	
		
	
}
