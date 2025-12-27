public class MoodAnalyser {
    private String message;

    public MoodAnalyser() {
        this.message = "";
    }

    public MoodAnalyser(String message) {
        this.message = message;
    }

    public String analyseMood() {
        try {
            message = message.toLowerCase();
            if (message.contains("sad") || message.contains("unhappy") || message.contains("depressed") || message.contains("cry") || message.contains("angry")) {
                return "Sad";
            } else {
                return "Happy";
            }
        } catch (Exception e) {
            return "Happy";
        }
    }
}
