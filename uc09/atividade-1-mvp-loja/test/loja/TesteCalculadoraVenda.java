package loja;

import java.math.BigDecimal;

/**
 * Testes automatizados simples, sem bibliotecas externas.
 */
public class TesteCalculadoraVenda {

    private static int testes = 0;

    public static void main(String[] args) {
        testarVenda("250", "0", false, "250.00");
        testarVenda("499,99", "0", false, "499.99");
        testarVenda("500", "0", false, "500.00");
        testarVenda("500", "10", false, "500.00");
        testarVenda("500,01", "10", true, "450.01");
        testarVenda("600", "10", true, "540.00");
        testarVenda("750,50", "12,5", true, "656.69");
        testarVenda("1000", "0", true, "1000.00");
        testarVenda("1000", "100", true, "0.00");
        testarVenda("600.05", "10", true, "540.05");

        rejeitarVenda("");
        rejeitarVenda("abc");
        rejeitarVenda("-20");
        rejeitarVenda("0");
        rejeitarVenda("10,123");
        rejeitarVenda("1.000,00");
        rejeitarVenda("NaN");
        rejeitarVenda("Infinity");

        rejeitarPercentual("");
        rejeitarPercentual("dez");
        rejeitarPercentual("-1");
        rejeitarPercentual("101");
        rejeitarPercentual("10%");

        System.out.println("Todos os " + testes + " testes passaram.");
    }

    private static void testarVenda(String venda, String desconto,
                                    boolean esperaDesconto, String esperado) {
        BigDecimal valor = CalculadoraVenda.lerValorVenda(venda);
        BigDecimal percentual = CalculadoraVenda.lerPercentual(desconto);
        boolean permiteDesconto = CalculadoraVenda.permiteDesconto(valor);
        BigDecimal total = CalculadoraVenda.calcularTotal(valor, percentual);
        if (permiteDesconto != esperaDesconto
                || !total.equals(new BigDecimal(esperado))) {
            throw new AssertionError("Falha: venda " + venda + ", desconto " + desconto
                    + ", total " + total + ", esperado " + esperado);
        }
        testes++;
        System.out.println("OK - venda " + venda + " / desconto " + desconto
                + "% / solicita desconto: " + permiteDesconto + " / total " + total);
    }

    private static void rejeitarVenda(String entrada) {
        try {
            CalculadoraVenda.lerValorVenda(entrada);
            throw new AssertionError("Valor aceito indevidamente: " + entrada);
        } catch (IllegalArgumentException ex) {
            testes++;
            System.out.println("OK - venda inválida rejeitada: \"" + entrada + "\"");
        }
    }

    private static void rejeitarPercentual(String entrada) {
        try {
            CalculadoraVenda.lerPercentual(entrada);
            throw new AssertionError("Percentual aceito indevidamente: " + entrada);
        } catch (IllegalArgumentException ex) {
            testes++;
            System.out.println("OK - desconto inválido rejeitado: \"" + entrada + "\"");
        }
    }
}
