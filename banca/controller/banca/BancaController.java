package banca;

import java.math.BigDecimal;
import java.util.List;

public class BancaController {

    private final BancaService service;

    public BancaController(BancaService service) {
        this.service = service;
    }

    public List<Derivato> getTutti() { return service.getDerivati(); }
    public List<Derivato> cercaCliente(String c) { return service.cercaPerCliente(c); }
    public List<Derivato> cercaPrefisso(String p) { return service.cercaPerPrefisso(p); }
    public List<Derivato> cercaNote(String p) { return service.cercaNelleNote(p); }
    public List<Derivato> getAttivi() { return service.filtraAttivi(); }
    public List<Derivato> filtraTipo(TipoDerivato t) { return service.filtraPerTipo(t); }
    public List<Derivato> filtraRischio(LivelloRischio r) { return service.filtraPerRischio(r); }
    public BigDecimal sommaNozionale() { return service.sommaNozionaleAttivi(); }
    public Derivato maxNozionale() { return service.maxNozionale(); }
    public boolean cambiaStato(int id) { return service.cambiaStato(id); }
    public String[] analizzaCodice(String codice) { return service.analizzaCodice(codice); }
}
