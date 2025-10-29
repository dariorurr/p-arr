package es.unileon.prg.tema7;

import java.io.BufferedInputStream;
import java.util.Scanner;

public class TecladoBasico {

    private static Scanner stdin = new Scanner(new BufferedInputStream(System.in));
    
    /**
     * Lee una linea por consola.
     *
     *
     * @return String Una linea con el comando.
     */
    public static String leerLinea() {
        String linea = "";

        if (stdin.hasNext()) {
            linea = stdin.nextLine();
        }
        
        System.out.println(linea);
        
        return linea;
    }

}
