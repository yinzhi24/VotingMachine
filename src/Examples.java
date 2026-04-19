import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Optional;

public class Examples {

    @Test
    public void testSetStrategy() {
        ElectionData electionData = new ElectionData(new MostFirstVotesStrategy());
        electionData.setStrategy(new MostAgreeableStrategy()); // Switching strategy
        assertNotNull(electionData); // Ensure no exceptions are thrown
    }

    @Test
    public void testMostFirstVotesStrategyWinner() {
        ElectionData electionData = new ElectionData(new MostFirstVotesStrategy());
        try {
            electionData.nominateCandidate("Alice");
            electionData.nominateCandidate("Bob");
            electionData.nominateCandidate("Charlie");
            electionData.submitVote("Alice", "Bob", "Charlie");
            electionData.submitVote("Alice", "Charlie", "Bob");

            Optional<String> winner = electionData.calculateWinner();
            assertTrue(winner.isPresent());
            assertEquals("Alice", winner.get());
        } catch (Exception e) {
            fail("Unexpected exception: " + e.getMessage());
        }
    }

    @Test
    public void testMostFirstVotesStrategyNoWinner() {
        ElectionData electionData = new ElectionData(new MostFirstVotesStrategy());
        try {
            electionData.nominateCandidate("Alice");
            electionData.nominateCandidate("Bob");
            electionData.nominateCandidate("Charlie");
            electionData.submitVote("Alice", "Bob", "Charlie");
            electionData.submitVote("Bob", "Charlie", "Alice");
            electionData.submitVote("Charlie", "Alice", "Bob");

            Optional<String> winner = electionData.calculateWinner();
            assertFalse(winner.isPresent()); // No clear winner
        } catch (Exception e) {
            fail("Unexpected exception: " + e.getMessage());
        }
    }

    @Test
    public void testMostAgreeableStrategyWinner() {
        ElectionData electionData = new ElectionData(new MostAgreeableStrategy());
        try {
            electionData.nominateCandidate("Alice");
            electionData.nominateCandidate("Bob");
            electionData.nominateCandidate("Charlie");

            // These votes should result in Bob winning due to 3 second votes
            electionData.submitVote("Alice", "Bob", "Charlie");
            electionData.submitVote("Charlie", "Bob", "Alice");
            electionData.submitVote("Alice", "Bob", "Charlie");

            Optional<String> winner = electionData.calculateWinner();
            assertTrue(winner.isPresent());
            assertEquals("Bob", winner.get()); // Bob has the most agreeable score
        } catch (Exception e) {
            fail("Unexpected exception: " + e.getMessage());
        }
    }


    @Test
    public void testMostAgreeableStrategyNoWinner() {
        ElectionData electionData = new ElectionData(new MostAgreeableStrategy());
        try {
            electionData.nominateCandidate("Alice");
            electionData.nominateCandidate("Bob");
            electionData.nominateCandidate("Charlie");

            // Equal agreeable votes across all candidates
            electionData.submitVote("Alice", "Bob", "Charlie");
            electionData.submitVote("Bob", "Alice", "Charlie");
            electionData.submitVote("Charlie", "Bob", "Alice");

            Optional<String> winner = electionData.calculateWinner();
            assertFalse(winner.isPresent()); // No clear winner due to tie
        } catch (Exception e) {
            fail("Unexpected exception: " + e.getMessage());
        }
    }
}
