package array;

public class Array {

	public static void main(String[] args) {
		String[] carros = {"camaro", "ferrari", "mustang", "maclaren", "bmw"};
		// índice do Array   [0]        [1]        [2]         [3]      [4]

		System.out.println("Tamanho do Array carros: " + carros.length);
		// System.out.println("Carro: " + carros[0]); -> "Carro: camaro"
		
		System.out.println();
		// percorrendo o array
		for (String carro: carros) {
			System.out.println("Carro: " + carro);
		}
		
		// modificando um valor do array
		carros[4] = "porsche";
		System.out.println("\nCarro: " + carros[4]);
	}
}

