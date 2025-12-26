import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        MoodAnalyser analyser=new MoodAnalyser();
        System.out.print("Enter a message: ");
        String message=sc.nextLine();
        String mood=analyser.analyseMood(message);
        System.out.println("You are having "+mood+" mood.");
    }
}
