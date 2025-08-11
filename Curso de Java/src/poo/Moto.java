package poo;

public class Moto extends Carro {
	int cilindradas;

	public Moto(int tipo, String nome, String marca, int ano, String cor,
    int cilindradas) {
		super(tipo, nome, marca, ano, cor);
		this.cilindradas = cilindradas;
		System.out.println("Motor: " + cilindradas + "cc");
	}

	void acelerar() {
		System.out.println("Vruuuumm… vruuuUUUUUU-TÁ-TÁ-TÁ-TÁ-TÁ-TÁ-TÁ-TÁ!!!");
	}
}
