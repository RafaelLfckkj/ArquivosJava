
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {

        File arquivo = new File("C:\\temp\\int.txt");
        Scanner Scan = null;

        try {
            Scan = new Scanner(arquivo);    
            while(Scan.hasNextLine()){
                System.out.println(Scan.nextLine());
            }
        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        finally{
            if(Scan != null){
                Scan.close();
            }
        }
    } 
}