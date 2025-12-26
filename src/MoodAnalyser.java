public class MoodAnalyser {
    public String analyseMood(String message) {
        if (message == null || message.isEmpty()) {
            return "Happy"; //if it is null then the mood is assumed to be happy
        }
        message=message.toLowerCase();
        if (message.contains("sad") || message.contains("unhappy") || message.contains("depressed") || message.contains("angry")) {
            return "Sad";
        } else {
            return "Happy";
        }
    }
}
