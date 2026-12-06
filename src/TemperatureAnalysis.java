
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TemperatureAnalysis {

    public static void main(String[] args) throws Exception {

        List<Double> temperatures = new ArrayList<>();

        File file = new File("temperatures.txt");
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextDouble()) {
            temperatures.add(scanner.nextDouble());
        }

        scanner.close();

        if (temperatures.isEmpty()) {
            System.out.println("No temperature data found.");
            return;
        }

double max = temperatures.get(0);
double min = temperatures.get(0);
double sum = 0;

 for (double temp : temperatures) {
if (temp > max) {
 max = temp;
            }
if (temp < min) {
                min = temp;
            }

            sum += temp;
        }

double average = sum / temperatures.size();

        System.out.println("Temperature Analysis");
        System.out.println("--------------------");
        System.out.println("Maximum Temperature: " + max);
        System.out.println("Minimum Temperature: " + min);
        System.out.println("Average Temperature: " + average);
    }
}
