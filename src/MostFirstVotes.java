import java.util.HashMap;
import java.util.Optional;

public class MostFirstVotes implements I3VoteStrategy {
    @Override
    public Optional<String> calculateWinner(HashMap<String, Votes> votes) {
        String winner = null;
        int maxFirstVotes = 0;
        for (String candidate : votes.keySet()) {
            int firstVotes = votes.get(candidate).getFirstVotes();
            if (firstVotes > maxFirstVotes) {
                maxFirstVotes = firstVotes;
                winner = candidate;
            } else if (firstVotes == maxFirstVotes) {
                winner = null; // Tie
            }
        }
        return Optional.ofNullable(winner);
    }
}
