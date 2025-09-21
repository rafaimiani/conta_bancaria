package conta_bancaria;

import java.util.Scanner;

public class Menu {

	 public static final String AZUL = "\u001B[34m";
	    public static final String RESET = "\u001B[0m";
	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		
		int opcaoMenuInicial;
		String nome = "";
		int agencia = 0;
		int conta = 0;
		int id = 0;
		int senha= 0;
		double saldo = 0.0;
		
		
		//Entrada de dados 
		
		System.out.println(AZUL + "$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$" + RESET);
		System.out.println(AZUL +"$$$$$$$$$$$$$$        BLUE BANK        $$$$$$$$$$$$$$$$$$" + RESET);
		System.out.println(AZUL +"$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$" + RESET);
		System.out.println(AZUL +"$$$$$$$$   Seja bem vindo ao seu mundo blue     $$$$$$$$$" + RESET);
		System.out.println(AZUL +"$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$"+ RESET);
		System.out.println(AZUL +"$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$"+ RESET);
		
		do {
			 System.out.println(AZUL + "\n=== BLUE BANK ==="+ RESET);
	            System.out.println("1 - Criar conta");
	            System.out.println("2 - Já tenho conta");
	            System.out.println("0 - Sair");
	            System.out.print("Escolha uma opção: ");
	            opcaoMenuInicial = leia.nextInt();
	            
	      switch (opcaoMenuInicial) {
	      
	      case 1:
	    	  leia.nextLine();
	    	  System.out.println("\n=== CRIAR CONTA ===");
	    	  
	    	  System.out.print("Digite seu nome: ");
	    	  nome = leia.nextLine();
	    	  
	    	  System.out.print("Digite o numero da sua agencia: ");
	    	  agencia = leia.nextInt();
	    	  
	    	  
	    	  System.out.print("Digite a sua conta: ");
	    	  conta = leia.nextInt();
	    	  
	    	  
	    	  System.out.print("Digite o seu CPF ( apenas numeros): ");
	    	  id = leia.nextInt();
	    	  
	    	  
	    	  System.out.print("Senha de 6 digitos: ");
	    	  senha = leia.nextInt();
	    	  
	    	  saldo = 0.0;
	    	  
	    	  
	    	  System.out.println("\nConta criada com sucesso! ");
	    	  System.out.println(" Bem vindo(a)," + nome + "!");
	    	  
	    	  menuConta (leia, nome, agencia, conta, id, senha, saldo);
              break;
              
	      case 2:
	    	  leia.nextLine();
              System.out.println(" Digite seu nome: ");
              nome = leia.nextLine();
              
              System.out.print("Digite o seu CPF ( apenas numeros): ");
	    	  id = leia.nextInt();
	    	  
	    	  
	    	  System.out.print("Senha de 6 digitos: ");
	    	  senha = leia.nextInt();
	    	  
	    	  menuConta(leia, nome, agencia, conta, id, senha, saldo);
	    	    break;
	    	  
            

          case 0:
              System.out.println("Encerrando sistema. Obrigado!");
              break;

          default:
              System.out.println("Opção inválida, tente novamente.");
      }

  } while (opcaoMenuInicial != 0);

  leia.close();
}

	private static void menuConta(Scanner leia, String nome, int agencia, int conta, int id, int senha, double saldo) {
		
	



         int opcao;
         double saque, deposito, transfer;
         
	      do { 
	    	  System.out.println("\n=== MENU DA CONTA ===");
	    	  System.out.println(" 1 Ver saldo ");
	    	  System.out.println(" 2 Depositar");
	    	  System.out.println(" 3 Sacar");
	    	  System.out.println(" 4 Transferir");
	    	  System.out.println(" 0 Sair");
	    	  System.out.print("Escolha uma opção: ");
	    	  opcao = leia.nextInt();
	    	  
	    	  switch (opcao) {
	    	      
	    	  case 1:
	                System.out.println("Saldo atual: R$ " + saldo);
	                break;
	                
	    	  case 2:
	                System.out.print("Digite o valor para depositar: R$ ");
	                deposito = leia.nextDouble();
	                
	                saldo += deposito;
	                System.out.println("Depósito realizado! Novo saldo: R$ " + saldo);
	                break;
	                
	    	  case 3 :     
	    		  System.out.println("Digite o valor para sacar: R$ " );
	    		   saque = leia.nextDouble();
	    		  
	    		   if (saque <= saldo) {
	    			    saldo -= saque;
	    			    System.out.println("Saque realizado! Novo saldo é : R$ " + saldo);
	    		
	    		  }else  {
	    			  System.out.println(" Saldo insuficiente !");
	    		  }
	    		  break;
	    		  
	    	       
	    	  case 4 :     
	    		  System.out.println("Digite o valor para transferir: R$ " );
	    		  transfer = leia.nextDouble();
	    		  
	    		  if (transfer <= saldo) {
	    			  saldo -= transfer;
	    			  System.out.println(" Transferência realizada! Novo saldo é : R$ " + saldo);
	    		  }else  {
	    			  System.out.println(" Saldo insuficiente !");
	    		  }
	    		  break;
	    		  
	    	  case 0 :
	    		  System.out.println(" Saindo da conta ..." );
	    		  break;
	    		  default:
	    		  System.out.println("Opção inválida, tente novamente.");
	    		  
	    	  }

	      } while(opcao != 0);
	  }
	    		  
	    			  
	    			  
	    		  
	    	  }
	      

		