import java.util.HashMap;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class ElectionData {
    private final HashMap<String, Votes> candidateVotes;
    private I3VoteStrategy strategy;

    public ElectionData(I3VoteStrategy strategy) {
        this.candidateVotes = new HashMap<>();
        this.strategy = strategy;
    }

    public void setStrategy(I3VoteStrategy strategy) {
        this.strategy = strategy;
    }

    public Set<String> getCandidates() {
        return new HashSet<>(candidateVotes.keySet());
    }

    public void nominateCandidate(String person) throws AlreadyNominatedException {
        if (candidateVotes.containsKey(person)) {
            throw new AlreadyNominatedException(person);
        }
        candidateVotes.put(person, new Votes(0, 0, 0));
    }

    public void submitVote(String first, String second, String third)
            throws CandidateNotNominatedException, MoreThanOnceException {
        // Check if all candidates are nominated
        if (!candidateVotes.containsKey(first)) {
            throw new CandidateNotNominatedException(first);
        }
        if (!candidateVotes.containsKey(second)) {
            throw new CandidateNotNominatedException(second);
        }
        if (!candidateVotes.containsKey(third)) {
            throw new CandidateNotNominatedException(third);
        }

        // Check for duplicate candidates in the vote
        if (first.equals(second) || first.equals(third) || second.equals(third)) {
            throw new MoreThanOnceException("Duplicate candidates in a single vote.");
        }

        // Cast votes
        candidateVotes.get(first).voteFirst();
        candidateVotes.get(second).voteSecond();
        candidateVotes.get(third).voteThird();
    }


    public Optional<String> calculateWinner() {
        return strategy.calculateWinner(new HashMap<>(candidateVotes));
    }
}
