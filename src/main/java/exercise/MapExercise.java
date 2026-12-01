package exercise;

import jdk.swing.interop.SwingInterOpUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapExercise {
    public static void main(String args[]) {
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Anna",30);
        ages.put("Ben",19);



        //System.out.println(ages.getOrDefault("Zed",0));

        Map<String, List<Integer>> hours = new HashMap<>();
        //hours.getOrDefault("Mia",new ArrayList<>()).add(2);
        hours.computeIfAbsent("Mia", k -> new ArrayList<>()).add(2);
        hours.computeIfAbsent("Mia", k -> new ArrayList<>()).add(3);

        hours.computeIfAbsent("Ben", k -> new ArrayList<>()).add(4);

        System.out.println(hours);

        for (Map.Entry<String, List<Integer>> artist : hours.entrySet()) {
            System.out.println(artist.getKey() + " -> " + artist.getValue().stream()
                    .mapToInt(k -> k).sum());
        }


    }
}
