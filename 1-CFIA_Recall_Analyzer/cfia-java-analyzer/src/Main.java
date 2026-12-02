import java.io.*;
import java.util.*;
import java.util.function.Consumer;

public class Main {
    static final String OPTION_1 = "1";
    static final String OPTION_2 = "2";
    static final String OPTION_3 = "3";

    public static void main(String[] args) {
        String pathToCSV = "C:\\Users\\CURahie\\Documents\\General\\project-vault\\1-CFIA_Recall_Analyzer\\cfia-java-analyzer\\data\\cfia_recalls.csv";
        List<RecallNotice> recalls = RecallParser.loadCSV(pathToCSV);
        RiskEngine engine = new RiskEngine(recalls);
        InputStream sysInput = System.in;
        Scanner scanner = new Scanner(sysInput);
        try (scanner) {
            boolean flag = true;
            while (flag) {
                String cliFormat = "\n1. Top Risks by Province | 2. Statistical Summary | 3. Exit";
                System.out.println(cliFormat);

                String cliPrompt = "Select option:" + " ";
                System.out.print(cliPrompt);

                String choice = scanner.nextLine();

                switch (choice) {
                    case OPTION_1:
                        String inputPrompt = "Enter province (e.g., ON, QC, National): ";
                        System.out.print(inputPrompt);

                        String province = scanner.nextLine();
                        List<RecallNotice> notices = engine.getTopRisksByProvince(province, 5);
                        Consumer<? super RecallNotice> output = System.out::println;

                        notices.forEach(output);
                        break;

                    case OPTION_2:
                        engine.printMathSummary();
                        break;

                    case OPTION_3:
                        flag = false;
                        break;

                    default:
                        break;
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}