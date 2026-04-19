import java.util.HashMap;
import java.util.Optional;

public class MostFirstVotesStrategy implements I3VoteStrategy {
    @Override
    public Optional<String> calculateWinner(HashMap<String, Votes> votes) {
        String winner = null;
        int maxVotes = 0;
        int totalVotes = votes.values().stream().mapToInt(Votes::getFirstVotes).sum();

        for (String candidate : votes.keySet()) {
            int firstVotes = votes.get(candidate).getFirstVotes();
            if (firstVotes > totalVotes / 2 && firstVotes > maxVotes) {
                winner = candidate;
                maxVotes = firstVotes;
            } else if (firstVotes == maxVotes) {
                winner = null; // Tie
            }
        }
        return Optional.ofNullable(winner);
    }
}
