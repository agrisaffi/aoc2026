package days.one;

import helpers.DayRunner;
import helpers.ReadDatFile;

import java.util.*;

public class DayOne implements DayRunner {

    List<String> input;
    Map<String, Integer> idCounts;

    public DayOne(String path){
        input = ReadDatFile.readFile(path);
        Collections.sort(input);
        idCounts = buildMap();
    }
    
    @Override
    public Object partOne() {
        int sol = 1;
        for(int i = 0; i < 3; i++){
            int curr = 0;
            String topKey = "";
            for (String key : idCounts.keySet()) {
                if(idCounts.get(key) > curr) {
                    curr = idCounts.get(key);
                    topKey = key;
                }
            }
            System.out.println("topKey "  + topKey);
            sol = sol * Integer.parseInt(topKey);
            idCounts.remove(topKey);
        }
        
        return sol;
    }

    @Override
    public Object partTwo() {
        int sol = 1;
        for(int i = 0; i < 3; i++){
            int curr = Integer.MAX_VALUE;
            String topKey = "";
            for (String key : idCounts.keySet()) {
                if(idCounts.get(key) < curr) {
                    curr = idCounts.get(key);
                    topKey = key;
                }
            }
            System.out.println("topKey "  + topKey);
            sol = sol * Integer.parseInt(topKey);
            idCounts.remove(topKey);
        }

        return sol;
    }
    
    private Map<String, Integer> buildMap(){
        Map<String, Integer> idCounts = new HashMap<>();
        for(String id : input) {
            if(idCounts.containsKey(id)) {
                idCounts.replace(id, idCounts.get(id) + 1);
            }
            else {
                idCounts.put(id, 1);
            }
        }
        return idCounts;
    }
}
