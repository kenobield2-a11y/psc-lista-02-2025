/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
	    
	     double preco,litros,totalpagar;
	    
	    
		System.out.print("Qual o preco atual do litro de gasolina? ");
		    preco = scanner.nextDouble();
		System.out.print("Quantos litros voce comprou? ");
		    litros = scanner.nextDouble();
	
		    
		totalpagar = preco*litros;
		
		System.out.println("Valor a pagar: "+totalpagar);
		
	}
}