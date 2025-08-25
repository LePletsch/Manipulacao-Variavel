import java.text.NumberFormat;
import java.util.Locale;

public class Atividade02 {
    public static void main(String[] args) {

        String nome = "Júlia";
        int idade = 25;
        double salarioBruto = 2800.00;
        int qtdMesesTrabalhados = 10;
        int qtdProdutosComprados = 200;
        double salarioAnualBruto = salarioBruto * qtdMesesTrabalhados;
        double salarioAnualLiquido = salarioAnualBruto - 1800;
        double valorProdutoComprado = 500;
        double valorMedioProduto = salarioBruto / valorProdutoComprado;

        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        String mensagemPersonalizada = "O salário anual líquido da " + nome + " é " + formatoMoeda.format(salarioAnualLiquido);

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Salário bruto mensal: " + formatoMoeda.format(salarioBruto));
        System.out.println("Quantidade de meses trabalhados no ano: " + qtdMesesTrabalhados);
        System.out.println("Quantidade de produtos comprados: " + qtdProdutosComprados);
        System.out.println("Salário anual bruto: " + formatoMoeda.format(salarioAnualBruto));
        System.out.println("Salário anual líquido: " + formatoMoeda.format(salarioAnualLiquido));
        System.out.println("Valor dos produtos comprados: " + formatoMoeda.format(valorProdutoComprado));
        System.out.println("Valor médio por Produto: " + formatoMoeda.format(valorMedioProduto));
        System.out.println(mensagemPersonalizada);

    }
}

