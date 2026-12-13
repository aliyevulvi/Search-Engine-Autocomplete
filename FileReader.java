import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

public class FileReader {
    public static HashMap<String, Integer>  read() {
        HashMap<String, Integer> data = new HashMap<>();
        
        Path path = Path.of("input files/input files/tr_24hour.tsv");

        try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\t");

                String col1 = parts[0];
                int col2 = Integer.parseInt(parts[1].trim());

                data.put(col1, col2);
            }
            
            return data;
        } catch (IOException e) {
            System.out.println("File Couldn't Read' " + e.getMessage());
            return null;
        }
    }
}
