public class AlreadyNominatedException extends Exception {
    public AlreadyNominatedException(String candidate) {
        super("Candidate " + candidate + " has already been nominated.");
    }
}
