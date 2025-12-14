package JavaLanguageFoundations.ExceptionHandling.CheckedAndUncheckedExceptions;

import java.io.File;
import java.io.FileReader;

public class CheckedExceptions {
    public void readFile() throws java.io.FileNotFoundException {
        File file = new File("test.txt");
        FileReader fr = new FileReader(file); // Checked Exception
    }
}
