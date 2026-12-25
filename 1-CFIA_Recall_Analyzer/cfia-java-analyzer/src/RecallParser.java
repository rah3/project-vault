import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RecallParser {
    public static List<RecallNotice> loadCSV(String path) {
        List<RecallNotice> list = new ArrayList<>();
        try (
            FileReader csvFile = new FileReader(path);
            BufferedReader br = new BufferedReader(csvFile);
        ) {
            String line = br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] cols = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
                if (cols.length >= 6) {
                    list.add(new RecallNotice(cols[0], cols[1], cols[2], cols[3], cols[4], cols[5]));
                }
            }
        } catch (IOException e) {
            String message = "Error reading CSV:" + " ";
            System.out.println(message + e.getMessage());
        }
        return list;
    }
}