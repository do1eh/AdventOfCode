package de.do1eh.Advent2026;
import de.do1eh.Advent2025.Tools;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

import static de.do1eh.Advent2025.Session.SESSION_COOKIE;

public class Day03 {

    /**
     * Tag 3:
     * Boah hier stand ich auf dem Schlauch.
     * Man sollte richtig lesen: Ein Square ist ein Quadrat, kein Rechteck
     * Ich hatte zuerst eine Ösung die alle Rechecke berechnet das war natürlich falsch
     * Als ich es dann checket hatte konnte ich ne Menge Code löschen.
     * Hab den Code allerdings nur angepasst und nicht neu gemacht, darum ist der auch nciht so dolle
     * aber funktioniert.
     * Es war aber bereits nach 22 UHr. Deswegen Part2 morgen in der Mittagspause
     */
    public void part1() {

        List<String> input = Tools.readUrlContent("https://adventofcode.com/2026/day/3/input", SESSION_COOKIE);
        //List<String> input =new ArrayList<>();
/*
        input.add("#####");
        input.add("#####");
        input.add("#####");
        input.add("#####");
        input.add("#####");
        //input.add(".#..#");
*/
        String eingabe = input.getFirst();

        long loesung = 0;
        HashMap<String,Boolean> dictionary= new HashMap<>();
        //Input in Boolean Array stecken (141x141)
        boolean[][] grid = new boolean[eingabe.length()][eingabe.length()];
        int gy = 0;
        for (String zeile : input) {
         for (int gx = 0; gx < eingabe.length(); gx++) {
                if (zeile.charAt(gx) == '#') {
                    grid[gx][gy] = true;
                }
            }
            gy++;
        }
        //Durchlaufen
        int obenlinksx;
        int obenlinksy;
        int obenrechtsx;
        int obenrechtsy;
        int untenlinksx=0;
        int untenlinksy=0;

        for(int y=0;y<eingabe.length()-1;y++) {
            for(int x=0;x<eingabe.length()-1;x++) {
                if (grid[x][y]) {
                  obenlinksx=x;
                  obenlinksy=y;
                  int y1 = y + 1;
                  while(y1<eingabe.length()) {
                      //nach unten suchen bis etwas gefunden wird
                      while (y1 < eingabe.length()-1 && !grid[x][y1]) {
                          y1++;
                      }
                      if (grid[x][y1]) {
                          untenlinksx = x;
                          untenlinksy = y1;
                      }
                      //die fehlenden punkte berechnen
                      obenrechtsx=obenlinksx+(untenlinksy-obenlinksy);
                      obenrechtsy=obenlinksy;
                      //Prüfen ob es ein Quadrat ist
                        if (obenlinksx>-1 &&obenlinksy>-1&&untenlinksx>-1 && untenlinksy>-1&&obenrechtsx<eingabe.length()){
                        if (grid[obenlinksx][obenlinksy] && grid[obenrechtsx][obenrechtsy] && grid[untenlinksx][untenlinksy] && grid[obenrechtsx][untenlinksy]) {
                              String loes = (obenlinksx + 1) + "," + (obenlinksy + 1) + " " + (obenrechtsx + 1) + "," + (untenlinksy + 1);
                              if (!dictionary.containsKey(loes)) {
                                  //System.out.println(loes);
                                  loesung++;
                                  dictionary.put(loes, true);
                              }
                          }
                        }
                         y1++;
                  }
                  }
                   //reset
                    untenlinksx=-1;
                    untenlinksy=-1;
             }
         }






        System.out.println("Loesung: "+loesung);
}






    /**
     * Tag 2 Teil 2:
     * Mit ein paar Überlegunegn recht einfach:
     * grid durchlaufen
     *  Wenn ein baum gedunden das rechteck im grid von baumx+1,baumy+1 bis ende durchlaufen
     *  Für jeden dort gefunfenen Baum
     *      distanz in x und y richtung vom ersten baum berechten dx=baum2x-baumx dy=baum2y-baumy
     *      prüfen ob baum2x-dy, baum2y+dx ein baum ist (baum3) und
     *      baum3x-dx,baum3y-dy auch ein baum ist (baum4)
     *      dann loesung ++
     *      am ende loesung+part1loesung
     */
    public void part2() {

        List<String> input = Tools.readUrlContent("https://adventofcode.com/2026/day/3/input", SESSION_COOKIE);
 /**
        List<String> input =new ArrayList<>();

        input.add("..#....");
        input.add("....#..");
        input.add(".#....#");
        input.add("...#...");
        input.add("#....#.");
        input.add("..#....");
        input.add("....#..");
*/
        String eingabe=input.getFirst();
        List<Integer> eingabeliste=new ArrayList<>();
        long loesung=0;

        //Input in Boolean Array stecken (141x141)
        boolean[][] grid = new boolean[eingabe.length()][eingabe.length()];
        int gy = 0;
        for (String zeile : input) {
            for (int gx = 0; gx < eingabe.length(); gx++) {
                if (zeile.charAt(gx) == '#') {
                    grid[gx][gy] = true;
                }
            }
            gy++;
        }
        //Durchlaufen
        int x1;
        int y1;
        int x2;
        int y2;
        int x3=0;
        int y3=0;
        int x4=0;
        int y4=0;

        for(int y=0;y<eingabe.length();y++) {
            for (int x = 0; x < eingabe.length() ; x++) {
                //Ersten Punkt finden
                if (grid[x][y]) {
                    x1 = x;
                    y1 = y;
                    //Jetzt rechteck rechts vom punkt durchlaufen
                    for (int ysubgrid = y1 + 1; ysubgrid < eingabe.length() ; ysubgrid++) {
                        for (int xsubgrid = x1 + 1; xsubgrid < eingabe.length() ; xsubgrid++) {
                            //zweiten Punkt finden
                            if (grid[xsubgrid][ysubgrid]) {
                                x2 = xsubgrid;
                                y2 = ysubgrid;
                                // Abstände berechnen
                                int dx = x2 - x1;
                                int dy = y2 - y1;
                                //3. Punkt berechnen
                                x3 = x2 - dy;
                                y3 = y2 + dx;
                                //4. Punkt berechnen
                                x4 = x3 - dx;
                                y4 = y3 - dy;
                                //Grenzen testen
                                if (x3 >= 0 && x3 <= eingabe.length() - 1 && y3 >= 0 && y3 <= eingabe.length() - 1 &&
                                        x4 >= 0 && x4 <= eingabe.length() - 1 && y4 >= 0 && y4 <= eingabe.length() - 1) {
                                    //Testen ob überall Bäume stehen
                                    if (grid[x1][y1] && grid[x2][y2] && grid[x3][y3] && grid[x4][y4]) {
                                        loesung++;
                                        //String loes = (x1 + 1) + "," + (y1 + 1) + " " + (x3 + 1) + "," + (y3 + 1);
                                        //System.out.println(loes);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        System.out.println("Loesung: "+(loesung+392)); //+392 aus part 1
    }
}
