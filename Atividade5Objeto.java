package Atividades06Do08De2025;

import atividades20do08de2025.Atividade5;

public class Atividade5Objeto {
	
public static void main(String[] args) {
		
		Atividade5 conta = new Atividade5();
		
		conta.setId(1234);
		conta.setTipoConta("Corrente");
		conta.setSaldo(100000);
		
		conta.exibirConta();
		System.out.println();
		
		conta.sacar();
		System.out.println();
		conta.exibirConta();
		
		System.out.println();
		conta.depositar();
		
		System.out.println();
		conta.exibirConta();
	}

}



