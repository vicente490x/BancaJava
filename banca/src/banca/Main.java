package banca;

public class Main {
    public static void main(String[] args) {
        String csvPath = args.length > 0 ? args[0] : "derivati.csv";
        Application.start(csvPath);
    }
}
