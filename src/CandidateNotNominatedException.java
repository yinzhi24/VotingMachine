public class CandidateNotNominatedException extends Exception {
    private final String candidate;

    public CandidateNotNominatedException(String candidate) {
        super("Candidate " + candidate + " has not been nominated.");
        this.candidate = candidate;
    }

    public String getCandidate() {
        return candidate;
    }
}
