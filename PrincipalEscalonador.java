package view;

import controller.EscalonadorController;
import controller.Fila;

public class PrincipalEscalonador {
    public static void main(String[] args) {
        Fila<String[]> fila = new Fila<>();
        String[] processos = {
                "notepad.exe;14","write.exe;35","chrome.exe;27",
                "acrobat.exe;52","firefox.exe;18","word.exe;25"
        };
        for (String p : processos) {
            String[] dados = p.split(";");
            fila.insert(dados);
        }
        EscalonadorController e = new EscalonadorController();
        e.escalonador(fila);
    }
}
