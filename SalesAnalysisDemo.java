import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * This class gets filename from a user and if file exists then constructs
 * an object.
 *
 * @author Yurii Shyba
 * @version 1.0
 * @since 11/20/2025
 */
public class SalesAnalysisDemo
{
    public static void main(String[] args) throws IOException
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the path to the SalesData.txt file: ");
        String filename = input.nextLine();
        
        File checkIfExist = new File(filename);
        while(!checkIfExist.exists())
        {
            System.out.print("File not found. Re-enter path:");
            filename= input.nextLine();
            checkIfExist = new File(filename);
        }
        
        SalesAnalysis salesAnalysis = new SalesAnalysis(filename);
        salesAnalysis.processFile();
        salesAnalysis.writeOutput();
    }
}