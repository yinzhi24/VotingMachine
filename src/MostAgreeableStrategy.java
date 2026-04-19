import java.util.HashMap;
import java.util.Optional;

public class MostAgreeableStrategy implements I3VoteStrategy {
    @Override
    public Optional<String> calculateWinner(HashMap<String, Votes> votes) {
        String winner = null;
        int maxAgreeableScore = 0;

        for (String candidate : votes.keySet()) {
            Votes v = votes.get(candidate);
            int agreeableScore = Math.max(v.getFirstVotes(), Math.max(v.getSecondVotes(), v.getThirdVotes()));

            if (agreeableScore > maxAgreeableScore) {
                maxAgreeableScore = agreeableScore;
                winner = candidate;
            } else if (agreeableScore == maxAgreeableScore) {
                winner = null; // Tie
            }
        }
        return Optional.ofNullable(winner);
    }
}
