package diariopressao;

import java.awt.Component;
import java.awt.Container;
import java.awt.FocusTraversalPolicy;
import java.util.List;

/** Sequência explícita e circular de foco, inclusive ao usar Shift+Tab. */
public final class OrdemFoco extends FocusTraversalPolicy {
    private final List<Component> ordem;
    public OrdemFoco(List<Component> elementos) { ordem = List.copyOf(elementos); }

    private Component proximo(Component atual, int direcao) {
        int i = ordem.indexOf(atual);
        if (i < 0) return direcao > 0 ? ordem.get(0) : ordem.get(ordem.size() - 1);
        for (int n = 1; n <= ordem.size(); n++) {
            Component candidato = ordem.get(Math.floorMod(i + n * direcao, ordem.size()));
            if (candidato.isEnabled() && candidato.isFocusable() && candidato.isVisible()) return candidato;
        }
        return atual;
    }

    @Override public Component getComponentAfter(Container c, Component atual) { return proximo(atual, 1); }
    @Override public Component getComponentBefore(Container c, Component atual) { return proximo(atual, -1); }
    @Override public Component getFirstComponent(Container c) { return ordem.get(0); }
    @Override public Component getLastComponent(Container c) { return ordem.get(ordem.size() - 1); }
    @Override public Component getDefaultComponent(Container c) { return getFirstComponent(c); }
}
