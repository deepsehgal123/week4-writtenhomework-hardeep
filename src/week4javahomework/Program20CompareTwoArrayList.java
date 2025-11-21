package week4javahomework;

import java.util.ArrayList;

public class Program20CompareTwoArrayList {
    public static void main(String[] args) {

        ArrayList<String> c1 = new ArrayList<>();
        c1.add("Red");
        c1.add("Green");
        c1.add("Black");
        c1.add("White");
        c1.add("Pink");

        ArrayList<String> c2 = new ArrayList<>();
        c2.add("Red");
        c2.add("Green");
        c2.add("Black");
        c2.add("Pink");

        ArrayList<String> result = new ArrayList<>();

        // Compare c1 with c2
        for (String element : c1) {
            if (c2.contains(element)) {
                result.add(element + " → Present");
            } else {
                result.add(element + " → Not Present");
            }
        }

        System.out.println("Comparison Result:");
        for (String line : result) {
            System.out.println(line);
        }
    }
}



