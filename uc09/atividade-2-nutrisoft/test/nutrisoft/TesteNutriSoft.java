package nutrisoft;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.lang.reflect.Field;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Testes automatizados das fórmulas, limites, validações e eventos Swing.
 * Não requer JUnit, conexão à internet nem uma sessão gráfica.
 */
public final class TesteNutriSoft {
    private static int testes;

    public static void main(String[] args) throws Exception {
        // Casos de fronteira das faixas de interpretação.
        perto("IMC", Calculos.imc(70, 1.75), 22.857142857142858);
        igual("IMC < 18,5", Calculos.classificarIMC(18.49), "Magreza");
        igual("IMC = 18,5", Calculos.classificarIMC(18.5), "Normal");
        igual("IMC = 24,9", Calculos.classificarIMC(24.9), "Normal");
        igual("IMC = 24,99", Calculos.classificarIMC(24.99), "Normal");
        igual("IMC = 25", Calculos.classificarIMC(25), "Sobrepeso");
        igual("IMC = 29,9", Calculos.classificarIMC(29.9), "Sobrepeso");
        igual("IMC = 30", Calculos.classificarIMC(30), "Obesidade");
        igual("IMC = 39,9", Calculos.classificarIMC(39.9), "Obesidade");
        igual("IMC = 40", Calculos.classificarIMC(40), "Obesidade grave");

        double homem = Calculos.gastoBasal(Calculos.Sexo.HOMEM, 70, 175, 30);
        double mulher = Calculos.gastoBasal(Calculos.Sexo.MULHER, 70, 175, 30);
        perto("Basal (Homem)", homem, 1703);
        perto("Basal (Mulher)", mulher, 1518.5);
        perto("Sedentário", Calculos.gastoTotal(homem, Calculos.Atividade.SEDENTARIO), 2043.6);
        perto("Leve", Calculos.gastoTotal(homem, Calculos.Atividade.LEVE), 2341.625);
        perto("Moderado", Calculos.gastoTotal(homem, Calculos.Atividade.MODERADO), 2639.65);
        perto("Ativo", Calculos.gastoTotal(homem, Calculos.Atividade.ATIVO), 2937.675);
        perto("Extremamente ativo", Calculos.gastoTotal(homem, Calculos.Atividade.EXTREMAMENTE_ATIVO), 3235.7);
        perto("Carboidratos", Calculos.carboidratos(2000), 250);
        perto("Proteínas", Calculos.proteinas(2000), 125);
        perto("Gorduras", Calculos.gorduras(2000), 55.55555555555556);
        perto("Decimal com vírgula", Calculos.lerPositivo("1,75", "Altura"), 1.75);
        perto("Decimal com ponto", Calculos.lerPositivo(" 70.5 ", "Peso"), 70.5);
        perto("Idade inteira", Calculos.lerIdade("30"), 30);
        invalido("Campo vazio", () -> Calculos.lerPositivo(" ", "Peso"));
        invalido("Texto", () -> Calculos.lerPositivo("abc", "Peso"));
        invalido("Zero", () -> Calculos.lerPositivo("0", "Altura"));
        invalido("Negativo", () -> Calculos.lerPositivo("-5", "Peso"));
        invalido("NaN", () -> Calculos.lerPositivo("NaN", "Peso"));
        invalido("Infinity", () -> Calculos.lerPositivo("Infinity", "Peso"));
        invalido("Idade decimal", () -> Calculos.lerIdade("30,5"));
        invalido("Idade zero", () -> Calculos.lerIdade("0"));
        invalido("Idade fora do limite do tipo int", () -> Calculos.lerIdade("999999999999999999"));
        invalido("Sexo ausente", () -> Calculos.gastoBasal(null, 70, 175, 30));
        invalido("Atividade ausente", () -> Calculos.gastoTotal(1703, null));
        invalido("Basal negativo", () -> Calculos.gastoBasal(Calculos.Sexo.HOMEM, 1, 1, 100));
        invalido("Altura zero na fórmula", () -> Calculos.imc(70, 0));
        invalido("Calorias negativas", () -> Calculos.carboidratos(-1));

        // Renderiza os painéis reais de Swing e simula os cliques de cálculo.
        SwingUtilities.invokeAndWait(() -> {
            try {
                Main.configurarAparencia();
                testarInterface(args.length > 0 ? new File(args[0]) : null);
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });
        System.out.println("Todos os " + testes + " testes passaram.");
    }

    private static void testarInterface(File evidencias) throws Exception {
        TelaInicial inicial = new TelaInicial();
        igual("Menu IMC", get(inicial, "btnIMC", JButton.class).getText(), "IMC");
        igual("Menu Gasto Calórico", get(inicial, "btnGasto", JButton.class).getText(), "Gasto Calórico");
        igual("Menu Recomendações", get(inicial, "btnRecomendacoes", JButton.class).getText(), "Recomendações");
        renderizar(inicial, evidencias, "01-menu.png");

        TelaIMC imc = new TelaIMC();
        clicar(imc);
        contem("IMC vazio", texto(imc, "lblAviso"), "Preencha");
        entrada(imc, "txtAltura", "abc");
        entrada(imc, "txtPeso", "70");
        clicar(imc);
        contem("IMC texto inválido", texto(imc, "lblAviso"), "número válido");
        entrada(imc, "txtAltura", "1,75");
        clicar(imc);
        igual("IMC resultado Swing", texto(imc, "lblResultado"), "22,86 kg/m²");
        igual("IMC interpretação Swing", texto(imc, "lblInterpretacao"), "Normal");
        igual("IMC limpa aviso", texto(imc, "lblAviso"), " ");
        renderizar(imc, evidencias, "02-imc.png");
        entrada(imc, "txtAltura", "0");
        clicar(imc);
        igual("IMC remove resultado anterior inválido", texto(imc, "lblResultado"), "—");

        TelaGastoCalorico gasto = new TelaGastoCalorico();
        JRadioButton mulher = get(gasto, "rbMulher", JRadioButton.class);
        JRadioButton homem = get(gasto, "rbHomem", JRadioButton.class);
        JComboBox<?> combo = get(gasto, "cmbAtividade", JComboBox.class);
        igual("Seleção inicial Mulher", mulher.isSelected(), false);
        igual("Seleção inicial Homem", homem.isSelected(), false);
        igual("Seleção inicial de atividade", combo.getSelectedIndex(), 0);
        igual("Lista de atividade com cinco opções e placeholder", combo.getItemCount(), 6);
        for (Calculos.Atividade atividade : Calculos.Atividade.values()) {
            igual("Opção " + atividade.name(), combo.getItemAt(atividade.ordinal() + 1), atividade.descricao);
        }
        clicar(gasto);
        contem("Gasto sem sexo", texto(gasto, "lblAviso"), "Selecione");
        mulher.doClick();
        homem.doClick();
        igual("Grupo exclusivo de sexo", mulher.isSelected(), false);
        clicar(gasto);
        contem("Gasto sem peso", texto(gasto, "lblAviso"), "Preencha");
        entrada(gasto, "txtPeso", "70");
        entrada(gasto, "txtAltura", "175");
        entrada(gasto, "txtIdade", "30");
        clicar(gasto);
        contem("Gasto sem atividade", texto(gasto, "lblAviso"), "Selecione o nível");
        combo.setSelectedIndex(3);
        clicar(gasto);
        igual("Gasto basal Swing", texto(gasto, "lblBasal"), "1.703,00 kcal/dia");
        igual("Gasto total Swing", texto(gasto, "lblTotal"), "2.639,65 kcal/dia");
        renderizar(gasto, evidencias, "03-gasto-calorico.png");
        mulher.doClick();
        combo.setSelectedIndex(1);
        clicar(gasto);
        igual("Gasto basal Mulher Swing", texto(gasto, "lblBasal"), "1.518,50 kcal/dia");
        igual("Gasto total Mulher Swing", texto(gasto, "lblTotal"), "1.822,20 kcal/dia");
        entrada(gasto, "txtIdade", "30,5");
        clicar(gasto);
        contem("Idade inválida na tela", texto(gasto, "lblAviso"), "anos inteiros");
        igual("Gasto limpa resultados inválidos", texto(gasto, "lblTotal"), "—");

        TelaRecomendacoes rec = new TelaRecomendacoes();
        clicar(rec);
        contem("Recomendações vazias", texto(rec, "lblAviso"), "Preencha");
        entrada(rec, "txtCalorias", "-2000");
        clicar(rec);
        contem("Calorias inválidas", texto(rec, "lblAviso"), "número válido");
        entrada(rec, "txtCalorias", "2000");
        clicar(rec);
        igual("Carboidratos Swing", texto(rec, "lblCarboidratos"), "250,00 g");
        igual("Proteínas Swing", texto(rec, "lblProteinas"), "125,00 g");
        igual("Gorduras Swing", texto(rec, "lblGorduras"), "55,56 g");
        renderizar(rec, evidencias, "04-recomendacoes.png");
    }

    private static <T> T get(JPanel painel, String nome, Class<T> tipo) throws Exception {
        Field campo = painel.getClass().getDeclaredField(nome);
        campo.setAccessible(true);
        return tipo.cast(campo.get(painel));
    }

    private static void entrada(JPanel painel, String nome, String valor) throws Exception {
        get(painel, nome, JTextField.class).setText(valor);
    }

    private static void clicar(JPanel painel) throws Exception {
        get(painel, "btnCalcular", JButton.class).doClick();
    }

    private static String texto(JPanel painel, String nome) throws Exception {
        return get(painel, nome, JLabel.class).getText();
    }

    private static void renderizar(JPanel painel, File pasta, String nome) throws Exception {
        Dimension d = painel.getPreferredSize();
        painel.setSize(d);
        layoutRecursivo(painel);
        verificarLimites(painel);
        ok("Layout sem componentes fora dos limites: " + nome + " (" + d.width + "x" + d.height + ")");
        if (pasta != null) {
            pasta.mkdirs();
            BufferedImage img = new BufferedImage(d.width, d.height, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = img.createGraphics();
            painel.printAll(g);
            g.dispose();
            ImageIO.write(img, "png", new File(pasta, nome));
        }
    }

    private static void layoutRecursivo(Container container) {
        container.doLayout();
        for (Component c : container.getComponents()) {
            if (c instanceof Container) layoutRecursivo((Container)c);
        }
    }

    private static void verificarLimites(JPanel painel) {
        for (Component c : painel.getComponents()) {
            if (c.getX() < 0 || c.getY() < 0 || c.getX() + c.getWidth() > painel.getWidth()
                    || c.getY() + c.getHeight() > painel.getHeight()) {
                throw new AssertionError("Componente fora dos limites: " + c);
            }
            if (c instanceof JPanel) verificarLimites((JPanel)c);
        }
    }

    private static void perto(String nome, double obtido, double esperado) {
        if (!Double.isFinite(obtido) || Math.abs(obtido - esperado) > 0.000001) {
            throw new AssertionError(nome + ": obtido " + obtido + ", esperado " + esperado);
        }
        ok(nome);
    }

    private static void igual(String nome, Object obtido, Object esperado) {
        if (!esperado.equals(obtido)) {
            throw new AssertionError(nome + ": obtido " + obtido + ", esperado " + esperado);
        }
        ok(nome);
    }

    private static void contem(String nome, String obtido, String esperado) {
        if (!obtido.contains(esperado)) {
            throw new AssertionError(nome + ": mensagem recebida: " + obtido);
        }
        ok(nome);
    }

    private static void invalido(String nome, Runnable operacao) {
        try {
            operacao.run();
            throw new AssertionError("Entrada inválida aceita: " + nome);
        } catch (IllegalArgumentException ex) {
            ok("Validação: " + nome);
        }
    }

    private static void ok(String nome) {
        testes++;
        System.out.println("OK - " + nome);
    }
}
