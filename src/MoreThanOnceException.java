public class MoreThanOnceException extends Exception {
    public MoreThanOnceException(String candidate) {
        super("Candidate " + candidate + " was voted for more than once in a single vote.");
    }
}
