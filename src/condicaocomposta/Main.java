package condicaocomposta;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
	
		
		int hora;
		Scanner sc = new Scanner (System.in);
		
		System.out.print("quantas horas?");
		hora = sc.nextInt();
		
		
		if (hora < 12 ){
			System.out.print("bom dia");
		}
		else{
			if (hora <18 ) {
				System.out.print("boa tarde");
			}
			else {
				System.out.print("boa noite");
			}
			
		}
		
		sc.close();
		
		}
}
// SE TIVER MAIS DE UMA CONDIÇÃO PODE SE ABRIR OUTRO ELSE COM UM IF E OUTRO ELSE DENTRO, IF PRECISA DE () E ELSE NAO PRECISA.