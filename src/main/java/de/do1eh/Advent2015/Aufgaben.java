package de.do1eh.Advent2015;

import java.lang.foreign.AddressLayout;

/**
 * Achtung: Zum Ausführen benötigt man noch das SESSION_COOKIE
 * Dieses findet man indem man sich mit einem beliebigen browser bei Adventofcode.com einloggt,
 * Mit F12 die Dev Tools aufruft und sucht dort unter Application->Cookies  den Wert von 'session'.
 * Diesen mit STRG+C kopieren und einer Variablen
 * public final static String SESSION_COOKIE = "xxxxxx"; zur Verügung stellen.
 */
public class Aufgaben {

    public void wieheisstdu(String name) {
        System.out.println("Ich heiße "+name);
    }

    public static void main(String[] args) {

        try {
           // Day05 advent = new Day05();
            //advent.part1();
            //advent.part2();
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        Aufgaben aufgaben=new Aufgaben();
        aufgaben.wieheisstdu("Ralf");
        aufgaben.wieheisstdu("Moritz");
        aufgaben.wieheisstdu("Nils");

        int fritz=5;
        int hans=7;

            System.out.println(fritz+hans);
        }






    }
