package controller;

import controller.Fila;

public class EscalonadorController {
    public void escalonador(Fila<String[]> fila) {
        while (!fila.isEmpty()) {
            String[] proc = fila.remove();
            String nome = proc[0];
            int tempo = Integer.parseInt(proc[1]);
            tempo--;
            System.out.println("Executando " + nome + " restante: " + tempo);
            if (tempo > 0) {
                proc[1] = String.valueOf(tempo);
                fila.insert(proc);
            }
        }
    }
}
