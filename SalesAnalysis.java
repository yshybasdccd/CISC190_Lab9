import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * This class reads from the input file sales data and totals each week sales
 * then shows summary per week and overal for a 4-week month
 * 
 * Input file is expected to contain one line per week with seven values that
 * are separated with comma
 *
 * @author Yurii Shyba
 * @version 1.2
 * @since 11/20/2025
 */
public class SalesAnalysis
{
    public static final int WEEKS_IN_MONTH = 4;
    private double[] weeklyTotal;
    private int lineNumber;
    private String inputFile;
    
    /**
     * Constructor for creating an object with input file name
     * 
     * @param inputFile the name of the text file with data
     */
    public SalesAnalysis(String inputFile)
    {
        this.inputFile = inputFile;
        weeklyTotal = new double[WEEKS_IN_MONTH];
        lineNumber = 0;
    }
    
    /**
     * Processes the input file line by line
     * Splits each line and assigns to array then passes it to setArrayElement
     * method
     * 
     * @throws IOException if the file cannot be read
     */
    public void processFile() throws IOException
    {
        File file = new File(inputFile);
        Scanner sc = new Scanner(file);
        while (sc.hasNextLine())
        {
            String line = sc.nextLine();
            String[] parts = line.split(",");
            setArrayElement(parts);
        }
        sc.close();
    }
    
    /**
     * Helper method that totals all seven inputs. Converts the element to 
     * double and then totals all of them
     * 
     * @param inArray an array of data to total
     */
    private void setArrayElement(String[] inArray)
    {
        double total =0;
        for (String value: inArray)
        {
            total += Double.parseDouble(value);
        }
        weeklyTotal[lineNumber] = total;
        lineNumber++;
    }
    
    /**
     * Processes total and provides output
     */
    public void writeOutput()
    {
        double totalSales = 0;
        double min = weeklyTotal[0];
        double max = weeklyTotal[0];
        int minWeek = 1;
        int maxWeek = 1;
        
        for (int i=0; i<WEEKS_IN_MONTH; i++)
        {
            double weekly = weeklyTotal[i];
            totalSales += weekly;
            if(weekly < min)
            {
                min = weekly;
                minWeek = i + 1;
            }
            if (weekly > max)
            {
                max = weekly;
                maxWeek = i + 1;
            }
            System.out.printf("Week%d Info%n", i + 1);
            System.out.printf("Total Sales: $%,.2f%n", weekly);
            System.out.printf("Avg Daily Sales for Week: $%,.2f%n%n", weekly/7);
        }
        System.out.printf("Total Sales for all Weeks: $%,.2f%n", totalSales);
        System.out.printf("Avg Weekly Sales: $%,.2f%n", totalSales / WEEKS_IN_MONTH);
        System.out.printf("Week%d had the highest amount of sales%n", maxWeek);
        System.out.printf("Week%d had the lowest amount of sales%n", minWeek);
    }
}