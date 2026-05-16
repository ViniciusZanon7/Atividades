package ProjetosSimplesFixacao;
import java.util.Scanner;

public class ValiadorDeVotacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome completo:");
        String nomeCompleto = scanner.nextLine();

        System.out.println("Qual é a sua idade?");
        int idade = scanner.nextInt();

        if (idade < 16) {
            System.out.println("Você é proibido de votar, menor de 16 anos.");
        } else if (idade >= 18 && idade <= 70) {
            System.out.println("Seu voto é obrigatório.");
        } else { System.out.println("Seu voto é opcional, quer votar?");
        }

        scanner.close();
    }
}
