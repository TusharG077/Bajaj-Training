package ExceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class FileNotFoundExce {
    public static void main(String[] args) {
        try{
            FileInputStream fc = new FileInputStream("text.txt");
        }catch (FileNotFoundException e){
            System.out.println(e.getMessage());
        }
    }


}
