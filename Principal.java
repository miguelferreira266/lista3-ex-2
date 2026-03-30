package view;

import pilha.PilhaStrings;

public class Principal {
    public static void main(String[] args) {
        PilhaStrings p = new PilhaStrings();
        // Considerando o topo como o primeiro elemento da figura: J G R B H L W
        // Monta a pilha inicial (base->topo): W, L, H, B, R, G, J
        String[] baseTopo = {"W","L","H","B","R","G","J"};
        for (String s: baseTopo) p.push(s);

        // Sequência de operações que gera Console: R W e Pilha Final: K G M B L
        // Pops necessários (imprimir apenas R e W)
        p.pop();            // J (descarta)
        p.pop();            // G (descarta)
        System.out.println(p.pop()); // R -> Console: R
        p.pop();            // B (descarta)
        p.pop();            // H (descarta)
        p.pop();            // L (descarta)
        System.out.println(p.pop()); // W -> Console: W

        // Reconstrói pilha final (topo->base = K, G, M, B, L)
        p.push("L");
        p.push("B");
        p.push("M");
        p.push("G");
        p.push("K");

        System.out.println("Pilha Final: " + p); // [topo -> K, G, M, B, L]
    }
}