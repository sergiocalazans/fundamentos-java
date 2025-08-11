package array;

import java.util.ArrayList;

public class ArrayL {

	public static void main(String[] args) {
		ArrayList<String> contatos = new ArrayList<>();
		contatos.add("Sérgio Calazans");
		contatos.add("99999-9999");
		contatos.add("sergio@email.com");
		contatos.add("José de Assis");
		contatos.add("55555-4444");
		contatos.add("ze@email.com");
		System.out.println("Tamanho do Array: " + contatos.size());
		System.out.println("--------------------------------------");
		System.out.println("Contatos:");
		
		for(String contato: contatos) {
			System.out.println(contato);
		}
	}
}

