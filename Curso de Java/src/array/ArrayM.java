package array;

public class ArrayM {

	public static void main(String[] args) {
		String[][] contatos = { 
				{ "Nome", "Número", "E-mail" }, 
				{ "Sérgio Calazans", "99999-9999", "sergio@email.com" },
				{ "José de Assis", "55555-4444", "ze@email.com" } };
		
		for (String[] contato : contatos) {
			System.out.println(contato[0] + " | " + contato[1] + " | " + 	contato[2]);
		}

	}

}
