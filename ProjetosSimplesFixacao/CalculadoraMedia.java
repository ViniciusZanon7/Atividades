package ProjetosSimplesFixacao;
public class CalculadoraMedia {
  public static void main(String[] args){

    double nota1 = 7.5;
    double nota2 = 8.0;
    double media = (nota1 + nota2) / 2;

    if (media >= 7.0) {
        System.out.println ("Aprovado! Média: " + media);
    }
    else if (media >= 5.0) {
        System.out.println ("Recuperação! Média: " + media);
    }
    else {
        System.out.println ("Reprovado! Média: " + media);
    }

}
    
}