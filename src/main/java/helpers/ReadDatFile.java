package helpers;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class ReadDatFile {
    public static List<String> readFile(String fileName) {
        List<String> dataInput = new ArrayList<>();

        try (Stream<String> stream = Files.lines(Paths.get(fileName))) {
            stream.forEach(dataInput::add);

        } catch (IOException e) {
            e.printStackTrace();
        }

        return dataInput;
    }

    public static String[][] readFileMtx(String fileName) {
        List<String> strings = readFile(fileName);
        String[][] data = new String[strings.size()][strings.getFirst().length()];
        for(int i = 0; i < strings.size(); i++){
            String curr = strings.get(i);
            for(int j = 0; j < curr.length(); j++){
                data[i][j] = curr.charAt(j) + "";
            }
        }
        return data;
    }
}