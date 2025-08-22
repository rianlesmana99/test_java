
import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    static ArrayList<Integer> dataScore = new ArrayList<>();

    public static void saveData(int score) {
        try {

            dataScore.add(score);

            File file = new File("highest.txt");
            
            if (!file.exists()) {
                file.createNewFile();
            }

            FileWriter data = new FileWriter("highest.txt");

            for (int i = 0; i < dataScore.size(); i++) {
                data.write(dataScore.get(i) + "\n");
            }

            data.close();
            
        } catch (IOException e) {
            e.getStackTrace();
        }
    }

    public static void main(String[] args) {
        int num1, num2, opt, level = 1, score = 0, option;
        double result, inputAnswer;
        String line;

        try {
            Random rand = new Random();
            Scanner scan = new Scanner(System.in);
            FileReader file = new FileReader("highest.txt");
            BufferedReader bufferedReader = new BufferedReader(file);
            
            

            while ((line = bufferedReader.readLine()) != null) {
                int numScore = Integer.parseInt(line);
                dataScore.add(numScore);
            }

            bufferedReader.close();

            while (true) {
                num1 = rand.nextInt(100) + 1;
                num2 = rand.nextInt(100) + 1;
                opt = rand.nextInt(4);

                System.out.println("Highest Score!");
                Collections.sort(dataScore, Collections.reverseOrder());

                for (int i = 0; i < dataScore.size(); i++) {
                    System.out.println("Player " + (i+1) + " : " + dataScore.get(i));
                }

                System.out.println("\n\nYour Score: " + score);
                System.out.println("Question" + level);
                switch (opt) {
                    case 0:
                        System.out.println(num1 + " + " + num2 + " = ?" );
                        result = num1 + num2;
                        break;
                    case 1:
                        System.out.println(num1 + " - " + num2 + " = ?" );
                        result = num1 - num2;
                        break;
                    case 2:
                        System.out.println(num1 + " x " + num2 + " = ?" );
                        result = num1 * num2;
                        break;
                    default:
                        System.out.println(num1 + " / " + num2 + " = ?" );
                        result = num1 / num2;
                        break;
                }
                System.out.print("Answer: ");
                inputAnswer = scan.nextDouble();

                if (inputAnswer == result) {
                    score += 10;
                    System.out.println("Congratulation!");
                } else {
                    System.out.println("Your answer is incorrect!");
                }

                if (level == 7) {
                    System.out.println("See youu!");
                    System.out.println("Your final score: " + score);

                    System.out.println("Do you want to save the score? (1. Yes/2. No): ");

                    option = scan.nextInt();

                    if (option == 1) {
                        saveData(score);
                    }

                    break;
                }

                level++;
            }

            scan.close();
        } catch (IOException e) {
            e.getStackTrace();
        }

        
    }
}