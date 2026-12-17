package nutrisoft;

import java.text.NumberFormat;
import java.util.Locale;

/** Fórmulas e validações da atividade, separadas da interface. */
public final class Calculos {
    private Calculos() { }

    public enum Sexo { MULHER, HOMEM }

    public enum Atividade {
        SEDENTARIO("Sedentário", 1.2),
        LEVE("Leve (exercício leve 1 a 3 dias/semana)", 1.375),
        MODERADO("Moderado (exercício moderado 3 a 5 dias/semana)", 1.55),
        ATIVO("Ativo (exercício pesado 5 a 6 dias/semana)", 1.725),
        EXTREMAMENTE_ATIVO("Extremamente ativo (exercício pesado diário)", 1.9);

        public final String descricao;
        public final double fator;
        Atividade(String descricao, double fator) {
            this.descricao = descricao;
            this.fator = fator;
        }
    }

    public static double lerPositivo(String texto, String campo) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Preencha o campo " + campo + ".");
        }
        // Aceita números com ponto ou vírgula decimal, sem separar milhares.
        String entrada = texto.trim();
        if (!entrada.matches("[0-9]+([.,][0-9]+)?")) {
            throw new IllegalArgumentException("Informe um número válido em " + campo + ".");
        }
        double valor;
        try {
            valor = Double.parseDouble(entrada.replace(',', '.'));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Informe um número válido em " + campo + ".");
        }
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException(campo + " deve ser maior que zero e finito.");
        }
        return valor;
    }

    public static int lerIdade(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Preencha o campo Idade.");
        }
        if (!texto.trim().matches("[0-9]+")) {
            throw new IllegalArgumentException("Informe a idade em anos inteiros.");
        }
        try {
            int idade = Integer.parseInt(texto.trim());
            if (idade <= 0) {
                throw new IllegalArgumentException("A idade deve ser maior que zero.");
            }
            return idade;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Informe uma idade válida.");
        }
    }

    private static double positivoFinito(double valor) {
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException("Confira os valores informados; cálculo fora do limite.");
        }
        return valor;
    }

    public static double imc(double pesoKg, double alturaM) {
        positivoFinito(pesoKg);
        positivoFinito(alturaM);
        return positivoFinito(pesoKg / (alturaM * alturaM));
    }

    public static String classificarIMC(double imc) {
        positivoFinito(imc);
        if (imc < 18.5) return "Magreza";
        if (imc < 25.0) return "Normal";
        if (imc < 30.0) return "Sobrepeso";
        if (imc < 40.0) return "Obesidade";
        return "Obesidade grave";
    }

    public static double gastoBasal(Sexo sexo, double pesoKg, double alturaCm, int idade) {
        if (sexo == null) throw new IllegalArgumentException("Selecione Mulher ou Homem.");
        positivoFinito(pesoKg);
        positivoFinito(alturaCm);
        positivoFinito(idade);
        double basal;
        if (sexo == Sexo.HOMEM) {
            basal = 66 + 13.8 * pesoKg + 5 * alturaCm - 6.8 * idade;
        } else {
            basal = 655 + 9.6 * pesoKg + 1.9 * alturaCm - 4.7 * idade;
        }
        return positivoFinito(basal);
    }

    public static double gastoTotal(double basal, Atividade atividade) {
        if (atividade == null) {
            throw new IllegalArgumentException("Selecione o nível de atividade.");
        }
        return positivoFinito(positivoFinito(basal) * atividade.fator);
    }

    public static double carboidratos(double calorias) {
        return positivoFinito(positivoFinito(calorias) * 0.50 / 4);
    }

    public static double proteinas(double calorias) {
        return positivoFinito(positivoFinito(calorias) * 0.25 / 4);
    }

    public static double gorduras(double calorias) {
        return positivoFinito(positivoFinito(calorias) * 0.25 / 9);
    }

    public static String formatar(double valor) {
        NumberFormat formato = NumberFormat.getNumberInstance(Locale.forLanguageTag("pt-BR"));
        formato.setMinimumFractionDigits(2);
        formato.setMaximumFractionDigits(2);
        return formato.format(valor);
    }
}
