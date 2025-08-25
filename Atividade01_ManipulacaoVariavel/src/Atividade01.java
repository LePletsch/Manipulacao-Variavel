
public class Atividade01 {
    public static void main(String[] args) {
        //Variáveis
        int idade1 = 20;
        int idade2 = 19;
        double alturaMetros = 1.65;
        String nome = "Ana";
        boolean estudante = true;
        int somaIdade = idade1 + idade2;
        double alturaMultiplicada = alturaMetros * 2;
        String saudacao = "Olá, " + nome + "!";

        //Exibição dos resultados
        System.out.println("Idade: " + idade1);
        System.out.println("Altura: " + alturaMetros);
        System.out.println("Nome: " + nome);
        System.out.println("É estudante? " + estudante);
        System.out.println("Soma das idades: " + somaIdade);
        System.out.println("Altura dobrada: " + alturaMultiplicada);
        System.out.println(saudacao);
    }
}

