package librarynet;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class CSVLogger {

    public static void log(String action, String details) {

        try {

            FileWriter fw =
                    new FileWriter("library_logs.csv", true);

            fw.write(
                    action + "," +
                    details + "," +
                    LocalDateTime.now() +
                    "\n");

            fw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}