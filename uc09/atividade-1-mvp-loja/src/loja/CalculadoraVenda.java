package loja;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Regras de cálculo e validação da venda.
 */
public final class CalculadoraVenda {

    private static final BigDecimal LIMITE_DESCONTO = new BigDecimal("500");
    private static final BigDecimal CEM = new BigDecimal("100");

    private CalculadoraVenda() {
    }

    public static BigDecimal lerValorVenda(String texto) {
        BigDecimal valor = lerNumero(texto);
        if (valor.signum() <= 0 || valor.scale() > 2) {
            throw new IllegalArgumentException(
                    "Informe um valor maior que zero, com até duas casas decimais.");
        }
        return valor;
    }

    public static BigDecimal lerPercentual(String texto) {
        BigDecimal percentual = lerNumero(texto);
        if (percentual.compareTo(CEM) > 0) {
            throw new IllegalArgumentException(
                    "O desconto deve estar entre 0 e 100%.");
        }
        return percentual;
    }

    private static BigDecimal lerNumero(String texto) {
        // Aceita vírgula ou ponto decimal, mas não letras, sinais ou símbolos.
        if (texto == null || !texto.trim().matches("[0-9]+([.,][0-9]+)?")) {
            throw new IllegalArgumentException(
                    "Informe apenas um número válido, sem separador de milhares.");
        }
        return new BigDecimal(texto.trim().replace(',', '.'));
    }

    public static boolean permiteDesconto(BigDecimal valor) {
        return valor.compareTo(LIMITE_DESCONTO) > 0;
    }

    public static BigDecimal calcularTotal(BigDecimal valor, BigDecimal percentual) {
        // A venda precisa ser estritamente maior do que R$ 500,00.
        if (!permiteDesconto(valor)) {
            percentual = BigDecimal.ZERO;
        }

        BigDecimal desconto = valor.multiply(percentual).movePointLeft(2);
        return valor.subtract(desconto).setScale(2, RoundingMode.HALF_UP);
    }
}
