public class MoodAnalyser {
    private String message;

    public MoodAnalyser() {
        this.message = "";
    }

    public MoodAnalyser(String message) {
        this.message = message;
    }
    public String analyseMood() throws MoodAnalyserException{
        if (message == null || message.equalsIgnoreCase("null")) {
            throw new MoodAnalyserException("Mood is given as Null", null, MoodAnalyserException.MoodAnalysisError.NULL_MOOD);
        }
        if (message.isEmpty() || message.equalsIgnoreCase("empty")) {
            throw new MoodAnalyserException("Mood is given as Empty", null, MoodAnalyserException.MoodAnalysisError.EMPTY_MOOD);
        }
        message = message.toLowerCase();
        if (message.contains("sad") || message.contains("unhappy") || message.contains("depressed") || message.contains("cry") || message.contains("angry")) {
            return "Sad";
        } else {
            return "Happy";
        }
    }
}
