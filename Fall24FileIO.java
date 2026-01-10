import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class Fall24FileIO {

    public static void main(String[] args) {
        try {

            // Writing 50 rand numbers to a file
            FileWriter fw = new FileWriter("numbers.txt");
            Random r = new Random();

            for (int i = 0; i < 50; i++) {
                int randomNum = r.nextInt(101);
                fw.append(randomNum + " ");
            }

            fw.close();

            // Reading the 50 random from a file
            Scanner sc = new Scanner(new File("numbers.txt"));

            // init counters and sum
            int sum = 0;
            int evenCount = 0;

            while (sc.hasNextInt()) {
                // reading the next integer in the file
                int num = sc.nextInt();

                // checking for even numbers only
                if (num % 2 == 0) {
                    sum += num;
                    evenCount++;
                }
            }

            if (evenCount > 0)
                System.out.println("Avrg even sum: " + sum / evenCount);
            else
                System.out.println("No even numbers were found!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
