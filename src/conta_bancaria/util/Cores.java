package conta_bancaria.util;

public class Cores {


public static final String RESET = "\u001B[0m";
public static final String PRETO = "\u001B[30m";
public static final String VERMELHO = "\u001B[31m";
public static final String VERDE = "\u001B[32m";
public static final String AMARELO = "\u001B[33m";
public static final String AZUL = "\u001B[34m";
public static final String MAGENTA = "\u001B[35m";
public static final String CIANO = "\u001B[36m";
public static final String BRANCO = "\u001B[37m";
public static final String TEXT_RED = null;
public static final int TEXT_YELLOW = 0;
public static final int ANSI_BLACK_BACKGROUND = 0;
public static final String TEXT_RED_BOLD = null;
public static final String TEXT_WHITE = null;
public static final String TEXT_WHITE_BOLD = null;

public static void main(String[] args) {
    System.out.println(VERMELHO + "Texto em vermelho" + RESET);
    System.out.println(VERDE + "Texto em verde" + RESET);
    System.out.println(AZUL + "Texto em azul" + RESET);
    System.out.println(AMARELO + "Texto em amarelo" + RESET);
    System.out.println("Texto normal sem cor");
}
}