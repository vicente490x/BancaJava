# BancaJava — gestione derivati finanziari

Applicazione console Java per la gestione di strumenti derivati (opzioni, future, swap, forward): codice, cliente, sottostante, nozionale, scadenza, livello di rischio e stato attivo, con dati su file CSV (`derivati.csv`).

## Tecnologie

Java (progetto Eclipse), persistenza su CSV, architettura a livelli `controller` / `service` / `model` / `view`, logging configurato (`LoggerConfig`).

## Struttura

```
banca/
├── src/banca/   # Main, Application, ServiceFactory, LoggerConfig
├── controller/  # package del livello controller
├── service/
├── model/
├── view/
└── derivati.csv
```

## Avvio

Importare la cartella `banca/` in Eclipse ed eseguire la classe `Main` del package `banca`, dalla cartella `banca/` in modo che `derivati.csv` venga trovato.

## Stato

Esercizio di studio avanzato: separazione a livelli, factory dei servizi e gestione di dati finanziari da CSV.
