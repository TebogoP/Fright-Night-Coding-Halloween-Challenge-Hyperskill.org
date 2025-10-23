import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        String content = Read.readFile(new File("src/resources/hyperskill-dataset-117289727.txt"));
        System.out.println(content);
        int total = Integer.MIN_VALUE;
        String[] contentArray = content.split(",");
        try{
            if(areNumbers(contentArray)) {
                total = calculateTotal(contentArray);
                System.out.println("Total is: "+total);
                displayDegree(total);
            }else {
                throw new NumberFormatException();
            }
        }catch (NumberFormatException nfe){
            System.out.println("Invalid input");
        }


    }
    public static int calculateTotal(String[] contentArray){
        return Arrays.stream(contentArray).mapToInt(Integer::parseInt).sum();
    }
    public static boolean areNumbers(String[] contentArray){
        return Arrays.stream(contentArray).allMatch(s -> s.matches("-?[0-9]+"));
    }
    public static void displayDegree(int total){
        String msg ="";
        if(total >= 0){
            msg= "Degree is: "+total%360;
        }else{
            msg= "Degree is "+ (total %360) +360;
        }
        System.out.println(msg);

    }
}