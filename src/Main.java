import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        String inputFile = "input.txt";
        if (args.length > 0) {
            inputFile = args[0];
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line = reader.readLine();
            if (line == null) {
                return;
            }

            int T = Integer.parseInt(line.trim());

            for (int t = 1; t <= T; t++) {
                line = reader.readLine();
                while (line != null && line.trim().isEmpty()) {
                    line = reader.readLine();
                }
                if (line == null) {
                    break;
                }

                StringTokenizer tokenizer = new StringTokenizer(line);
                double a0 = Double.parseDouble(tokenizer.nextToken());
                double a1 = Double.parseDouble(tokenizer.nextToken());
                double b0 = Double.parseDouble(tokenizer.nextToken());
                double b1 = Double.parseDouble(tokenizer.nextToken());
                int n = Integer.parseInt(tokenizer.nextToken());

                double probabilitate;
                if (n % 2 == 0) {
                    probabilitate = a0 * a0 + a1 * a1;
                } else {
                    probabilitate = ((a0 + b0) * (a0 + b0) + (a1 + b1) * (a1 + b1)) / 2.0;
                }

                if (Math.abs(probabilitate) < 1e-12) {
                    probabilitate = 0.0;
                }

                System.out.printf(Locale.US, "%.6f\n", probabilitate);
            }
        }
    }
}
