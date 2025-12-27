public class MoodAnalyserException extends Exception{
    public enum MoodAnalysisError {
        NULL_MOOD, EMPTY_MOOD
    }
    public MoodAnalysisError errorType;

    public MoodAnalyserException(String message, Throwable cause, MoodAnalysisError errorType) {
        super(message, cause);
        this.errorType = errorType;
    }
}
