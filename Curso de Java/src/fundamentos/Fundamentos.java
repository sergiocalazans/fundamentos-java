package fundamentos;

public class Fundamentos {

	public static void main(String[] args) {
		String nome;
		int idade = 18;
		char sexo = 'M';
		double altura = 1.70;
		boolean casado = false;
		nome = "Sérgio Calazans";
		System.out.println("Uso de variáveis");
		System.out.println("Exemplos:");
		System.out.println("Nome: " + nome);
		System.out.println("Idade: " + idade);
		System.out.println("Sexo: " + sexo);
		System.out.println("Altura: " + altura);
		System.out.println("Casado: " + casado);
		
		System.out.println("_________________________");
		System.out.println("Operadores Aritméticos");
		System.out.println("Exemplos:");
		double i = 10;
		System.out.println("i = " + i);
		System.out.println("i = " + i + " + 5 | i = " + (i + 5));
		System.out.println("i = " + i + " - 5 | i = " + (i - 5));
		System.out.println("i = " + i + " * 5 | i = " + (i * 5));
		System.out.println("i = " + i + " / 5 | i = " + (i / 5));
		System.out.println("i = " + i + " % 5 | i = " + (i % 5));
		
		System.out.println("_________________________");
		System.out.println("Atribuições");
		System.out.println("Exemplos:");
		System.out.println("i += 5       | i = " + (i += 5));
		System.out.println("i -= 5       | i = " + (i -= 5));
		System.out.println("i *= 5       | i = " + (i *= 5));
		System.out.println("i /= 5       | i = " + (i /= 5));
		i++;
		System.out.println("i++          | i = " + i);
		i--;
		System.out.println("i--          | i = " + i);
		
		System.out.println("____________________________________");
		System.out.println("ESTRUTURAS DE CONTROLE");
		System.out.println("");
		System.out.println("Estrutura de controle condicional:");
		
		System.out.println("");
		System.out.println("Exemplo 1 - Uso do 'IF'");
		if (sexo == 'M') {
			System.out.println("Alistamento militar obrigatório");
		}
		
		System.out.println("");
		System.out.println("Exemplo 2 - Uso do 'IF - ELSE'");
		if (idade < 18) {
			System.out.println("Menor de idade");
		} else {
			System.out.println("Maior de idade");
		}
		
		System.out.println("");
		System.out.println("Exemplo 3 - Uso do 'ELSE IF'");
		if (idade < 16) {
			System.out.println("PROIBIDO VOTAR");
		} else if (idade >= 18 && idade <= 70){
			System.out.println("VOTO OBRIGATÓRIO");
		} else {
			System.out.println("VOTO FACULTATIVO");
		}
		
		System.out.println("");
		System.out.println("Exemplo 4 - Uso do 'SWITCH CASE'");
		System.out.println("1. Cadastro de clientes");
		System.out.println("2. Cadastro de produtos");
		System.out.println("3. Relatórios");
		int opcao = 1;
		switch (opcao) {
		case 1:
			System.out.println("CLIENTES");
			break;
		case 2:
			System.out.println("PRODUTOS");
			break;
		case 3:
			System.out.println("RELATÓRIOS");
			break;
		default:
			System.out.println("Opção inválida");
			break;
		}
		
		System.out.println("");
		System.out.println("Estrutura de repetição:");
		
		System.out.println("");
		System.out.println("Exemplo 5 - Uso do 'FOR'");
		for (int j = 10; j > 0; j--) {
			System.out.println(j);
		}
		
		System.out.println("");
		System.out.println("Exemplo 6 - Tabuada");
		for (int tabuada = 1; tabuada <= 10; tabuada++) {
			System.out.println("");
			for (int valor = 1; valor <= 10; valor++) {
				System.out.println(tabuada + " x " + valor + " = " + (tabuada * valor));
			}
		}
		
		System.out.println("");
		System.out.println("Exemplo 7 - Uso da estrutura 'WHILE'");
		int contador = 1;
		while (contador <= 10) {
			System.out.println(contador);
			contador++;
		}
		
		System.out.println("");
		System.out.println("Exemplo 8 - Uso da estrutura 'DO WHILE'");
		char novoJogo;
		do {
			System.out.println("Deseja jogar novamente (s/n)?");
			novoJogo = 'n';
		} while (novoJogo == 's');
		System.out.println("GAME OVER");
	}

}