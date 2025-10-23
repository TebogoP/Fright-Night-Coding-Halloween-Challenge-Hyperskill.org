import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Read {

    public static String  readFile(File file) throws FileNotFoundException {
        try(Scanner sc = new Scanner(file)){
            return sc.nextLine();
        }
    }
}
