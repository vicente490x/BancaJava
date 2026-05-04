package banca;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class ConsoleView {

    private final BancaController controller;
    private final Scanner input = new Scanner(System.in);

    public ConsoleView(BancaController controller) {
        this.controller = controller;
    }

    public void mostraMenu() {
        int scelta;
        do {
            stampaMenu();
            String line = input.nextLine().trim();
            if (line.isEmpty()) continue;
            try {
                scelta = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Inserisci un numero valido.");
                continue;
            }
            switch (scelta) {
                case 1 -> stampaLista(controller.getTutti());
                case 2 -> {
                    System.out.print("Cliente: ");
                    stampaLista(controller.cercaCliente(input.nextLine().trim()));
                }
                case 3 -> {
                    System.out.print("Prefisso codice: ");
                    stampaLista(controller.cercaPrefisso(input.nextLine().trim()));
                }
                case 4 -> {
                    System.out.print("Parola nelle note: ");
                    stampaLista(controller.cercaNote(input.nextLine().trim()));
                }
                case 5 -> stampaLista(controller.getAttivi());
                case 6 -> {
                    System.out.print("Tipo (OPZIONE/FUTURE/SWAP/FORWARD): ");
                    try {
                        TipoDerivato t = TipoDerivato.valueOf(input.nextLine().trim().toUpperCase());
                        stampaLista(controller.filtraTipo(t));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Tipo non valido.");
                    }
                }
                case 7 -> {
                    System.out.print("Rischio (BASSO/MEDIO/ALTO): ");
                    try {
                        LivelloRischio r = LivelloRischio.valueOf(input.nextLine().trim().toUpperCase());
                        stampaLista(controller.filtraRischio(r));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Rischio non valido.");
                    }
                }
                case 8 -> {
                    BigDecimal tot = controller.sommaNozionale();
                    System.out.println("Nozionale totale attivi: " + tot);
                }
                case 9 -> {
                    Derivato max = controller.maxNozionale();
                    if (max != null) max.stampaDettagli();
                    else System.out.println("Nessun derivato presente.");
                }
                case 10 -> {
                    System.out.print("ID derivato da cambiare: ");
                    try {
                        int id = Integer.parseInt(input.nextLine().trim());
                        if (controller.cambiaStato(id)) System.out.println("Stato modificato.");
                        else System.out.println("ID non trovato.");
                    } catch (NumberFormatException e) {
                        System.out.println("ID non valido.");
                    }
                }
                case 11 -> {
                    System.out.print("Codice da analizzare: ");
                    String[] parti = controller.analizzaCodice(input.nextLine().trim());
                    for (String p : parti) System.out.println(p);
                }
                case 0 -> System.out.println("Uscita...");
                default -> System.out.println("Scelta non valida.");
            }
        } while (true);
    }

    private void stampaMenu() {
        System.out.println("\n===== MENU DERIVATI =====");
        System.out.println("1. Visualizza tutti");
        System.out.println("2. Cerca per cliente");
        System.out.println("3. Cerca per prefisso codice");
        System.out.println("4. Cerca nelle note");
        System.out.println("5. Visualizza attivi");
        System.out.println("6. Filtra per tipo");
        System.out.println("7. Filtra per rischio");
        System.out.println("8. Calcola nozionale totale attivi");
        System.out.println("9. Trova nozionale massimo");
        System.out.println("10. Cambia stato derivato");
        System.out.println("11. Analizza codice");
        System.out.println("0. Esci");
        System.out.print("Scelta: ");
    }

    private void stampaLista(List<Derivato> lista) {
        if (lista == null || lista.isEmpty()) {
            System.out.println("Nessun risultato.");
            return;
        }
        for (Derivato d : lista) d.stampaDettagli();
    }
}
