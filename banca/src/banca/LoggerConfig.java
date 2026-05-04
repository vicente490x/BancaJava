package banca;

import java.io.IOException;
import java.util.logging.*;

public final class LoggerConfig {

    private static final String LOG_FILE = "app.log";
    private static final Level DEFAULT_LEVEL = Level.INFO;

    private LoggerConfig() { }

    public static void configureRootLogger() {
        Logger root = Logger.getLogger("");
        // rimuove i handler di default
        for (Handler h : root.getHandlers()) {
            root.removeHandler(h);
        }

        // Console handler
        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(DEFAULT_LEVEL);
        consoleHandler.setFormatter(new SimpleFormatter());
        root.addHandler(consoleHandler);

        // File handler con rotazione: 3 file da 1MB ciascuno
        try {
            Handler fileHandler = new FileHandler(LOG_FILE, 1_000_000, 3, true);
            fileHandler.setLevel(DEFAULT_LEVEL);
            fileHandler.setFormatter(new SimpleFormatter());
            root.addHandler(fileHandler);
        } catch (IOException e) {
            // Se non possiamo creare il file di log, logghiamo l'errore sulla console
            System.err.println("Impossibile inizializzare file di log: " + e.getMessage());
        }

        root.setLevel(DEFAULT_LEVEL);
    }
}
