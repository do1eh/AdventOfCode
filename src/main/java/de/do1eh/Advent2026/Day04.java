package de.do1eh.Advent2026;
import de.do1eh.Advent2025.Tools;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static de.do1eh.Advent2025.Session.SESSION_COOKIE;

public class Day04 {

    /**
     * Tag 4:
     *
     */
    public void part1() {

        List<String> input = Tools.readUrlContent("https://adventofcode.com/2026/day/4/input", SESSION_COOKIE);
        //List<String> input =new ArrayList<>();
/*
        input.add("#####");
        input.add("#####");
        input.add("#####");
        input.add("#####");
        input.add("#####");
        //input.add(".#..#");
*/      String[] alphabet={"r","o","y","g","b","v"};

        for (String barcode:input) {





        }


        long loesung = 0;



        System.out.println("Loesung: "+loesung);
}






   /**
     */
    public void part2() {
        List<String> input=List.of(Tools.readUrlContent("https://adventofcode.com/2026/day/2/input",SESSION_COOKIE).getFirst().split(","));

        long loesung=0;


        System.out.println("Loesung: "+loesung);
    }
}
