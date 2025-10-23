import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        String content = Read.readFile(new File("src/resources/hyperskill-dataset-117272256.txt"));
        HashMap<String, Long> map = addToMap(content.split(""));
        String[] code = new String[10];
        Compare.sortByValue(map).keySet().toArray(code);
        displayCode(code);
    }

    public static HashMap<String,Long> addToMap(String[] arrayContent) {
        HashMap<String, Long> map = new HashMap<>();
        for(int i = 0; i < 10; i++) {
            String val = String.valueOf(i);
            long count = GenerateStream.getStreamFrom(arrayContent).filter(p -> p.equals(val)).count();
            System.out.println(val+" count :"+count);
            map.put(val, count);
        }
        return map;
    }

    public static void displayCode(String[] code){
        System.out.print("The code is: ");
        for(int i = 9; i >= 6; i--){
            System.out.print(code[i]);
        }
    }
}