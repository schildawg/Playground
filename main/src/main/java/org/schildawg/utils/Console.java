package org.schildawg.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

import lombok.val;

/**
 * Convenience class for console output.
 */
public final class Console {
    /**
     * Writes to console.
     * @param value the value.
     */
    public static void write(String value) {
        System.out.print(process(value));
    }

    /**
     * Writes to console.
     * @param value the value.
     */
    public static void writeLn(String value) {
        System.out.println(" " + process(value));
    }

    private static String process(String value) {
        return value.
            replace("[blue]", "\u001B[34m").
            replace("[green]", "\u001B[32m").
            replace("[yellow]", "\u001B[33m").
            replace("[cyan]", "\u001B[36m").
            replace("[reset]",  "\u001B[0m");
    }

    public static void writeLn() {
        System.out.println();
    }

    /**
     * Reads from the Console.
     * @return value read.
     */
    public static String readLn() {
       try {
            val bufferRead = new BufferedReader(new InputStreamReader(System.in));
            return bufferRead.readLine();
       }
       catch(IOException e) {
           e.printStackTrace();
       }
       return "";
    }
}
