package array;

import java.util.Scanner;

public class Baralho {

    public static void main(String[] args) {
        // Arrays com faces e naipes
        String[] faces = {
            "Ás", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Valete", "Dama", "Rei"
        };

        String[] naipes = {
            "Copas", "Ouros", "Espadas", "Paus"
        };

        // Scanner para interação
        Scanner teclado = new Scanner(System.in);
        System.out.println("==== Sorteador de Cartas ====");
        System.out.print("Pressione ENTER para sortear uma carta...");
        teclado.nextLine();

        // Sorteio entre 0 e 51
        int numeroSorteado = (int) (Math.random() * 52);

        // Determinar face e naipe
        int indiceFace = numeroSorteado % 13; // 0 a 12
        int indiceNaipe = numeroSorteado / 13; // 0 a 3

        // Exibir carta sorteada
        System.out.println("\nCarta sorteada:");
        System.out.println(faces[indiceFace] + " de " + naipes[indiceNaipe]);

        teclado.close();
    }
}

