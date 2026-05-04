package banca;

public class ServiceFactory {

    private final String csvPath;

    public ServiceFactory(String csvPath) {
        this.csvPath = csvPath;
    }

    public BancaService createService() {
        return new BancaService();
    }

    public BancaController createController(BancaService service) {
        return new BancaController(service);
    }

    public ConsoleView createView(BancaController controller) {
        return new ConsoleView(controller);
    }

    public String getCsvPath() {
        return csvPath;
    }
}
