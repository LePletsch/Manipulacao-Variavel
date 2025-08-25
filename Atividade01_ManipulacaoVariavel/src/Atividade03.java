import java.text.NumberFormat;
import java.util.Locale;

public class Atividade03 {
    public static void main(String[] args) {
        String nomeProduto = "Casaco";
        double precoUnitario = 98;
        int qtdProdutosComprados = 2;
        double taxaImpostoPorcentual = 0.02;
        double margemLucroPorcentual = 0.10;

        double valorTotalSemImposto = precoUnitario * qtdProdutosComprados;
        double valorImposto = valorTotalSemImposto * taxaImpostoPorcentual;
        double valorTotalComImposto = valorTotalSemImposto + valorImposto;

        double valorMargemLucro = valorTotalComImposto * margemLucroPorcentual;
        double valorTotalComLucro = valorTotalComImposto + valorMargemLucro;
        double precoUnitarioComLucro = valorTotalComLucro / qtdProdutosComprados;

        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        System.out.println("Nome do produto: " + nomeProduto);
        System.out.println("Preço unitário do produto: " + formatoMoeda.format(precoUnitario));
        System.out.println("Quantidade de produtos comprados: " + qtdProdutosComprados);
        System.out.println("Taxa de imposto sobre o produto: " + taxaImpostoPorcentual);
        System.out.println("Margem de lucro desejada: " + margemLucroPorcentual);
        System.out.println("Valor total sem impostos: " +formatoMoeda.format(valorTotalSemImposto));
        System.out.println("Valor do imposto sobre o produto: " + formatoMoeda.format(valorImposto));
        System.out.println("Valor total com impostos: " + formatoMoeda.format(valorTotalComImposto));
        System.out.println("Valor da margem de lucro desejada: " + formatoMoeda.format(valorMargemLucro));
        System.out.println("Valor total com lucro desejado: " + formatoMoeda.format(valorTotalComLucro));
        System.out.println("Preço de venda unitário com margem de lucro desejado: " + formatoMoeda.format(precoUnitarioComLucro));
        System.out.println("O valor total do " + nomeProduto + " com impostos fica " + formatoMoeda.format(valorTotalComLucro) + ", o preço unitário sugerido de venda seria " + formatoMoeda.format(precoUnitarioComLucro));

    }
}

