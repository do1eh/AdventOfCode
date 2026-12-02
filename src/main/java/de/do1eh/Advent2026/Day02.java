package de.do1eh.Advent2026;
import de.do1eh.Advent2025.Tools;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static de.do1eh.Advent2025.Session.SESSION_COOKIE;

public class Day02 {

    /**
     * Tag 2: Agrarroboter läuft die bunten markierungen ab die unendlich in der reihenfolge
     * rot,orange,gelb,grün,blau und violett vorliegen.Er geht immer zur nächsten Markierung laut Input.
     * Welche Strecke legt er zurück?
     *  Algo:
     *             pos=1
     *             Input durchlaufen {
     *                 Umwandeln in Zahlen r=1 o=2 y=3 g=4 b=5 v=6 und als ziel speichern
     *                 strecke= ziel-pos
     *                 if strecke<1 strecke+=6
     *                 loesung+=strecke
     *                 pos=ziel
     */
    public void part1() {
        List<String> input=List.of(Tools.readUrlContent("https://adventofcode.com/2026/day/2/input",SESSION_COOKIE).getFirst().split(","));
        String eingabe=input.getFirst();
        long loesung=0;
        int pos=1;
        int ziel=0;
        for (int i=0;i<eingabe.length();i++) {
            ziel=wandeln(eingabe.charAt(i));
            int strecke=ziel-pos;
            if (strecke<1) {strecke+=6;};
            loesung+=strecke;
            pos=ziel;
        }
        System.out.println("Loesung: "+loesung);
    }

    /**
     * Hilfsmethode zum Umwandeln von Farben in Zahlen
     * @param input
     * @return
     */
    private int wandeln(char input) {
        int rueckgabe=0;
        switch (input) {
            case 'r':
            rueckgabe=1;
            break;
            case 'o':
                rueckgabe=2;
                break;
            case 'y':
                rueckgabe=3;
                break;
            case 'g':
                rueckgabe=4;
                break;
            case 'b':
                rueckgabe=5;
                break;
            case 'v':
                rueckgabe=6;
                break;
        }

       return  rueckgabe;
    }

    /**
     * Tag 2 Teil 2:
     * Durch umsortieren der Eingabe die Wegstrecke des Roboters maximieren
     * Zuerst eingabe in liste  umwandeln wobei r diesnmal 7 wird da diese zuerst durchlaufen werden solllen.
     * Danach die restlichen Farben un absteigeneder reihenfolge.
     * Algo: Input absteigent sortieren.
     * Dann die  r's in einsen wandeln.
     * Rest wie in Teil 1.
     *
     */
    public void part2() {
        List<String> input=List.of(Tools.readUrlContent("https://adventofcode.com/2026/day/2/input",SESSION_COOKIE).getFirst().split(","));
        String eingabe=input.getFirst();
        List<Integer> eingabeliste=new ArrayList<>();
        long loesung=0;
        for (int i=0;i<eingabe.length();i++) {
            int temp = wandeln(eingabe.charAt(i));
            if (temp == 1) {
                temp = 7;
            }
            eingabeliste.add(temp);
        }
        eingabeliste.sort(Comparator.reverseOrder());
        int pos=1;
        for (Integer ziel:eingabeliste) {
            if (ziel==7) {ziel=1;}
            System.out.println(ziel);
            int strecke=ziel-pos;
            if (strecke<1) {strecke+=6;};
            loesung+=strecke;
            pos=ziel;
        }
        System.out.println("Loesung: "+loesung);
    }
}
