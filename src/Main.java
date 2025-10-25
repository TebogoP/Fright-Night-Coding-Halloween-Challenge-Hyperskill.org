import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        String content = Read.readFile(new File("src/resources/hyperskill-dataset-117318861.txt"));
        System.out.println(content);
        String[] arrayLetter =content.split("");

        for (String letterInQuestion : arrayLetter) {
            displayWord(letterInQuestion,arrayLetter);
        }

    }

    public static void displayWord(String letterInQuestion, String[] lettersArray){
        long count =  Arrays.stream(lettersArray).filter(letter -> letter.equals(letterInQuestion)).count();
        if (count ==1 )
            System.out.print(letterInQuestion.toLowerCase());
    }

}