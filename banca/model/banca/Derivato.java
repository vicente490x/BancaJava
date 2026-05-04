package banca;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Rappresenta un contratto derivato.
 */
public class Derivato extends Contratto {

    private String codice;
    private String sottostante;
    private BigDecimal nozionale;
    private LocalDate scadenza;
    private TipoDerivato tipoDerivato;
    private LivelloRischio rischio;
    private boolean attivo;
    private String note;

    public Derivato(int id,
                    String cliente,
                    String codice,
                    String sottostante,
                    BigDecimal nozionale,
                    LocalDate scadenza,
                    TipoDerivato tipoDerivato,
                    LivelloRischio rischio,
                    boolean attivo,
                    String note) {
        super(id, cliente);
        this.codice = codice;
        this.sottostante = sottostante;
        this.nozionale = nozionale;
        this.scadenza = scadenza;
        this.tipoDerivato = tipoDerivato;
        this.rischio = rischio;
        this.attivo = attivo;
        this.note = note;
    }

    public String getCodice() {
        return codice;
    }

    public String getSottostante() {
        return sottostante;
    }

    public BigDecimal getNozionale() {
        return nozionale;
    }

    public LocalDate getScadenza() {
        return scadenza;
    }

    public TipoDerivato getTipoDerivato() {
        return tipoDerivato;
    }

    public LivelloRischio getRischio() {
        return rischio;
    }

    public boolean isAttivo() {
        return attivo;
    }

    public String getNote() {
        return note;
    }

    public void setAttivo(boolean attivo) {
        this.attivo = attivo;
    }

    public void setNote(String note) {
        this.note = note;
    }

    /**
     * Stampa i dettagli del derivato in console.
     */
    public void stampaDettagli() {
        System.out.println("ID: " + getId());
        System.out.println("Codice: " + codice);
        System.out.println("Cliente: " + getCliente());
        System.out.println("Sottostante: " + sottostante);
        System.out.println("Nozionale: " + nozionale);
        System.out.println("Scadenza: " + scadenza);
        System.out.println("Tipo: " + tipoDerivato);
        System.out.println("Rischio: " + rischio);
        System.out.println("Attivo: " + attivo);
        System.out.println("Note: " + note);
        System.out.println("-----------------------------------");
    }
}
