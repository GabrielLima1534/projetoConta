package contaEX;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		ContaBancaria  cb = new ContaBancaria();
		
		System.out.println(cb.getSaldo());
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite o valor de depósito: ");
		
		cb.depositar(sc.nextDouble());
		
		System.out.println(cb.getSaldo());
		
		System.out.println("Digite o valor do saque: ");
		
		cb.sacar(sc.nextDouble());
		
		System.out.println(cb.getSaldo());

		

	}

}
