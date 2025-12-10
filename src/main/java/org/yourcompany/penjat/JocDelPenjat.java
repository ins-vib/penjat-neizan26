package org.yourcompany.penjat;

import java.util.Random;
import java.util.Scanner;

public class JocDelPenjat {

    // Paraules disponibles
    private static final String[] PARAULES = {
            "hola", "cadira", "tisores", "riu", "fotografia", "escala",
            "llibre", "ordinador", "ratoli", "armari", "pati", "programa", "columna"
    };

    // Dibuixos del penjat segons errors (0..6)
    private static final String[] DIBUIXOS = {
            """
               +---+
                   |
                   |
                   |
                  ===
            """,
            """
               +---+
               O   |
                   |
                   |
                  ===
            """,
            """
               +---+
               O   |
               |   |
                   |
                  ===
            """,
            """
               +---+
               O   |
              /|   |
                   |
                  ===
            """,
            """
               +---+
               O   |
              /|\\  |
                   |
                  ===
            """,
            """
               +---+
               O   |
              /|\\  |
              /    |
                  ===
            """,
            """
               +---+
               O   |
              /|\\  |
              / \\  |
                  ===
            """
    };

    private static final int MAX_ERRORS = 6;

    private static final Random random = new Random();
    private static final Scanner sc = new Scanner(System.in);

    // ─────────────────── MAIN ───────────────────

    public static void main(String[] args) {

        String paraula = obtenirParaula();
        char[] estat = inicialitzarEstat(paraula);
        int errors = 0;

        System.out.println("Benvingut al joc del Penjat!");
        System.out.println();

        // Bucle principal de joc
        while (errors < MAX_ERRORS && !paraulaCompletada(estat)) {

            System.out.println("PARAULA:");
            mostrarEstat(estat);
            System.out.println();
            System.out.println("Errors: " + errors + "/" + MAX_ERRORS);
            mostrarNinot(errors);

            char lletra = demanarLletra();

            boolean encert = actualitzarEstat(estat, paraula, lletra);

            if (encert) {
                System.out.println("Molt bé! La lletra '" + lletra + "' hi és!");
            } else {
                System.out.println("Llàstima! La lletra '" + lletra + "' NO hi és.");
                errors++;
            }

            System.out.println("-----------------------------------");
        }

        // Final de la partida
        if (paraulaCompletada(estat)) {
            System.out.println("Has guanyat! La paraula era: " + paraula);
        } else {
            System.out.println("Has perdut! La paraula era: " + paraula);
            mostrarNinot(MAX_ERRORS);
        }
    }

    //  ---- MÈTODES REQUERITS ----

    /**
     * Retorna una paraula seleccionada aleatòriament del array PARAULES.
     */
    public static String obtenirParaula() {
        int index = random.nextInt(PARAULES.length);
        return PARAULES[index];
    }

    /**
     * Mostra el dibuix del penjat segons el nombre d’errors (0..6).
     */
    public static void mostrarNinot(int errors) {
        if (errors < 0) {
            errors = 0;
        } else if (errors > MAX_ERRORS) {
            errors = MAX_ERRORS;
        }
        System.out.println(DIBUIXOS[errors]);
    }

    /**
     * Demana una lletra vàlida (entre 'a' i 'z').
     * Repeteix fins que l’usuari entri una lletra correcta.
     */
    public static char demanarLletra() {
        while (true) {
            System.out.print("Entra una lletra: ");
            String entrada = sc.nextLine().trim().toLowerCase();

            if (entrada.length() == 1) {
                char c = entrada.charAt(0);
                if (c >= 'a' && c <= 'z') {
                    return c;
                }
            }
            System.out.println("Entrada no vàlida. Has d'escriure una sola lletra de la 'a' a la 'z'.");
        }
    }

    /**
     * Crea l’estat inicial ple de '_', amb la mateixa mida que la paraula.
     */
    public static char[] inicialitzarEstat(String paraula) {
        char[] estat = new char[paraula.length()];
        for (int i = 0; i < paraula.length(); i++) {
            estat[i] = '_';
        }
        return estat;
    }

    /**
     * Actualitza l’estat amb la lletra encertada.
     * Torna true si la lletra hi és a la paraula, false en cas contrari.
     */
    public static boolean actualitzarEstat(char[] estat, String paraula, char lletra) {
        boolean trobat = false;

        for (int i = 0; i < paraula.length(); i++) {
            if (paraula.charAt(i) == lletra && estat[i] == '_') {
                estat[i] = lletra;
                trobat = true;
            }
        }

        return trobat;
    }

    /**
     * Mostra l’estat actual de la paraula (_ per lletres ocultes).
     */
    public static void mostrarEstat(char[] estat) {
        for (int i = 0; i < estat.length; i++) {
            System.out.print(estat[i] + " ");
        }
        System.out.println();
    }

    /**
     * Comprova si la paraula ja s’ha completat (no queden '_').
     */
    public static boolean paraulaCompletada(char[] estat) {
        for (char c : estat) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }
}
