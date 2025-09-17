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
	    
	    int nota1,nota2,nota3,nota4,media;
	    
		System.out.print("Digite a primeira nota: ");
		    nota1 = scanner.nextInt();
		System.out.print("Digite a segunda nota: ");
		    nota2 = scanner.nextInt();
		System.out.print("Digite a terceira nota: ");
		    nota3 = scanner.nextInt();
		System.out.print("Digite a quarta nota: ");
		    nota4 = scanner.nextInt();
		    
		media = nota1+nota2+nota3+nota4/4;
		
		System.out.println("A media entre as notas: "+media);
		
	}
}