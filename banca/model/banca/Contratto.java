package banca;

/**
 * Classe base per i contratti.
 */
public class Contratto {

    private int id;
    private String cliente;

    public Contratto(int id, String cliente) {
        this.id = id;
        this.cliente = cliente;
    }

    public int getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
}
