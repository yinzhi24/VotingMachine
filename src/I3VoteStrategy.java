import java.util.HashMap;
import java.util.Optional;

public interface I3VoteStrategy {
    Optional<String> calculateWinner(HashMap<String, Votes> votes);
}
