package JavaLanguageFoundations.ExceptionHandling.TryAndCatch;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class FileReaderDemo {

    public void readFile(String filename) {
        try {
            File file = new File(filename);
            FileReader fr = new FileReader(file); // Checked exception
            System.out.println("File found: " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        } finally {
            System.out.println("File read attempt finished");
        }
    }
}
