package banca;

public final class Application {

    private Application() { }

    public static void start(String csvPath) {
        LoggerConfig.configureRootLogger();

        try {
            ServiceFactory factory = new ServiceFactory(csvPath);
            BancaService service = factory.createService();
            BancaController controller = factory.createController(service);
            ConsoleView view = factory.createView(controller);

            service.caricaDaCsv(csvPath);
            view.mostraMenu();

        } catch (Exception e) {
            java.util.logging.Logger.getLogger(Application.class.getName())
                .log(java.util.logging.Level.SEVERE, "Errore avvio applicazione", e);
        }
    }
}
