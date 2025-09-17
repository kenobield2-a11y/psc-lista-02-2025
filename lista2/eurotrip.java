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
	    
	     double alemanha,portugal,italia,pessoas,valortotal;
	    
	    
		System.out.print("Qual o valor de uma viajem para a Alemanha? ");
		alemanha = scanner.nextDouble();
		System.out.print("Qual o valor de uma viajem para Portugal? ");
		portugal = scanner.nextDouble();
	    System.out.print("Qual o valor de uma viajem para a Italia? ");
	    italia = scanner.nextDouble();
		    
		System.out.print("Quantas pessoas vao fazer a viajem? ");
		    pessoas = scanner.nextDouble();
	
		    
		valortotal = alemanha+portugal+italia*pessoas;
		
		System.out.println(String.format("Valor total da viagem: "+"%.2f",valortotal));
		
	}
}