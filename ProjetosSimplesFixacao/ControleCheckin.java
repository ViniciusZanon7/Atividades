package ProjetosSimplesFixacao;
import java.util.ArrayList;
import java.util.Scanner;

public class ControleCheckin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomeHospede = new ArrayList<>();
        boolean continuar = true;
        while (continuar) {
            System.out.println("Menu:");
            System.out.println("Digite 1 para cadastrar hóspede");
            System.out.println("Digite 2 para listar hóspedes");
            System.out.println("Digite 3 para sair");
            int opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao){
                case 1:
                    System.out.println("Digite o nome do hóspede:");
                    String nome = scanner.nextLine();
                    nomeHospede.add(nome);
                    System.out.println("Hóspede cadastrado com sucesso!");
                    break;
                case 2:
                    if (nomeHospede.isEmpty()) {
                        System.out.println("Nenhum hóspede cadastrado.");
                    } else {
                    System.out.println("Lista de hóspedes:");
                    for (String hospede : nomeHospede) {
                        System.out.println(hospede);
                    }
                    }
                    break;
                case 3:
                    System.out.println("Saindo do programa...");
                    continuar = false;
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        }

        scanner.close();
    }
}