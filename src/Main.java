import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a message: ");
        String message=sc.nextLine();
        MoodAnalyser analyser=new MoodAnalyser(message);
        String mood = analyser.analyseMood();
        System.out.println("You are having "+mood+" mood.");
    }
}
