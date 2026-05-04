package banca;

import java.io.BufferedReader;
import java.io.FileReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class BancaService {

    private final List<Derivato> derivati = new ArrayList<>();

    @SuppressWarnings("unused")
	public void caricaDaCsv(String filePath) {
        derivati.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String header = br.readLine(); // salta intestazione
            String riga;
            int lineNumber = 1;
            while ((riga = br.readLine()) != null) {
                lineNumber++;
                String[] campi = riga.split(",", -1);
                if (campi.length < 10) {
                    System.err.println("Riga malformata " + lineNumber + ": " + riga);
                    continue;
                }
                try {
                    int id = Integer.parseInt(campi[0].trim());
                    String codice = campi[1].trim();
                    String cliente = campi[2].trim();
                    String sottostante = campi[3].trim();
                    BigDecimal nozionale = new BigDecimal(campi[4].trim());
                    LocalDate scadenza = LocalDate.parse(campi[5].trim());
                    TipoDerivato tipo = TipoDerivato.valueOf(campi[6].trim().toUpperCase());
                    LivelloRischio rischio = LivelloRischio.valueOf(campi[7].trim().toUpperCase());
                    boolean attivo = Boolean.parseBoolean(campi[8].trim());
                    String note = campi[9].trim();

                    Derivato d = new Derivato(id, cliente, codice, sottostante,
                            nozionale, scadenza, tipo, rischio, attivo, note);
                    derivati.add(d);

                } catch (DateTimeParseException | IllegalArgumentException e) {
                    System.err.println("Errore parsing riga " + lineNumber + ": " + e.getMessage());
                }
            }
            System.out.println("Caricati " + derivati.size() + " derivati.");
        } catch (Exception e) {
            System.err.println("Errore lettura file CSV: " + e.getMessage());
        }
    }

    public List<Derivato> getDerivati() {
        return new ArrayList<>(derivati);
    }

    public List<Derivato> cercaPerCliente(String cliente) {
        List<Derivato> out = new ArrayList<>();
        for (Derivato d : derivati)
            if (d.getCliente().equalsIgnoreCase(cliente))
                out.add(d);
        return out;
    }

    public List<Derivato> cercaPerPrefisso(String prefisso) {
        List<Derivato> out = new ArrayList<>();
        for (Derivato d : derivati)
            if (d.getCodice().startsWith(prefisso))
                out.add(d);
        return out;
    }

    public List<Derivato> cercaNelleNote(String parola) {
        List<Derivato> out = new ArrayList<>();
        for (Derivato d : derivati)
            if (d.getNote().toLowerCase().contains(parola.toLowerCase()))
                out.add(d);
        return out;
    }

    public List<Derivato> filtraAttivi() {
        List<Derivato> out = new ArrayList<>();
        for (Derivato d : derivati)
            if (d.isAttivo())
                out.add(d);
        return out;
    }

    public List<Derivato> filtraPerTipo(TipoDerivato tipo) {
        List<Derivato> out = new ArrayList<>();
        for (Derivato d : derivati)
            if (d.getTipoDerivato() == tipo)
                out.add(d);
        return out;
    }

    public List<Derivato> filtraPerRischio(LivelloRischio rischio) {
        List<Derivato> out = new ArrayList<>();
        for (Derivato d : derivati)
            if (d.getRischio() == rischio)
                out.add(d);
        return out;
    }

    public BigDecimal sommaNozionaleAttivi() {
        BigDecimal tot = BigDecimal.ZERO;
        for (Derivato d : derivati)
            if (d.isAttivo())
                tot = tot.add(d.getNozionale());
        return tot;
    }

    public Derivato maxNozionale() {
        Derivato max = null;
        for (Derivato d : derivati)
            if (max == null || d.getNozionale().compareTo(max.getNozionale()) > 0)
                max = d;
        return max;
    }

    public boolean cambiaStato(int id) {
        for (Derivato d : derivati) {
            if (d.getId() == id) {
                d.setAttivo(!d.isAttivo());
                return true;
            }
        }
        return false;
    }

    public String[] analizzaCodice(String codice) {
        return codice.split("-");
    }
}
