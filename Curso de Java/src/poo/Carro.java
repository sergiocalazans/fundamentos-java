package poo;

import java.util.Random;

public class Carro {
	int tipo;
	String veiculo;
	String nome;
	String marca;
	int ano;
	String cor;
	Random gerador = new Random();
	int chassi = gerador.nextInt(1000);
	
	public Carro() {
		System.out.println("Chassi: " + chassi);
	}
	
	public Carro(int tipo, String nome, String marca, int ano, String cor) {
		this.tipo = tipo;
		this.nome = nome;
		this.marca = marca;
		this.ano = ano;
		this.cor = cor;
		
		switch (tipo) {
		case 1:
			veiculo = "Carro";
			break;
		case 2:
			veiculo = "Moto";
			break;
		default:
			System.out.println("Opção Inválida!");
			break;
		}
		
		System.out.println("Chassi: " + chassi);
		System.out.println(veiculo + ": " + nome);
		System.out.println("Marca: " + marca);
		System.out.println("Ano: " + ano);
		System.out.println("Cor: " + cor);
	}
	
	void ligar() {
		System.out.println("engine ON..........");
	}
	
	void desligar() {
		System.out.println("engine OFF..........");
	}
	
	void acelerar() {
		System.out.println("vrummmmmmmmm");
	}
}