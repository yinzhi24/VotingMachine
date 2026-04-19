import java.util.Scanner;

public class VotingMachine {
    private final ElectionData electionData;
    private final Scanner scanner;

    public VotingMachine() {
        this.electionData = new ElectionData(new MostFirstVotesStrategy());
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        VotingMachine machine = new VotingMachine();
        machine.run();
    }

    public void run() {
        while (true) {
            System.out.println("Current candidates are: " + electionData.getCandidates());
            System.out.println("Do you want to [n]ominate someone, [v]ote for someone, change winner [s]trategy, see who [w]on, or [q]uit?");
            String input = scanner.nextLine().trim().toLowerCase();

            switch (input) {
                case "n":
                    handleNominate();
                    break;
                case "v":
                    handleVote();
                    break;
                case "s":
                    handleChangeStrategy();
                    break;
                case "w":
                    handleWinner();
                    break;
                case "q":
                    System.out.println("Thanks for voting!");
                    return;
                default:
                    System.out.println("Invalid input. Try again.");
            }
        }
    }

    private void handleNominate() {
        System.out.println("Who do you want to nominate?");
        String candidate = scanner.nextLine().trim();
        try {
            electionData.nominateCandidate(candidate);
            System.out.println(candidate + " nominated successfully.");
        } catch (AlreadyNominatedException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleVote() {
        System.out.println("Who is your first choice?");
        String first = scanner.nextLine().trim();
        System.out.println("Who is your second choice?");
        String second = scanner.nextLine().trim();
        System.out.println("Who is your third choice?");
        String third = scanner.nextLine().trim();

        try {
            electionData.submitVote(first, second, third);
            System.out.println("Vote submitted successfully.");
        } catch (CandidateNotNominatedException e) {
            System.out.println(e.getMessage());
            handleNominateOnVote(e.getCandidate());
        } catch (MoreThanOnceException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleNominateOnVote(String candidate) {
        System.out.println("Would you like to nominate " + candidate + "? [y]/[n]");
        String input = scanner.nextLine().trim().toLowerCase();
        if (input.startsWith("y")) {
            try {
                electionData.nominateCandidate(candidate);
                System.out.println(candidate + " nominated successfully.");
            } catch (AlreadyNominatedException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void handleChangeStrategy() {
        System.out.println("Which strategy would you like to use? most [f]irst votes or most [a]greeable?");
        String input = scanner.nextLine().trim().toLowerCase();
        switch (input) {
            case "f":
                electionData.setStrategy(new MostFirstVotesStrategy());
                System.out.println("Strategy changed to Most First Votes.");
                break;
            case "a":
                electionData.setStrategy(new MostAgreeableStrategy());
                System.out.println("Strategy changed to Most Agreeable.");
                break;
            default:
                System.out.println("Invalid input. Strategy not changed.");
        }
    }

    private void handleWinner() {
        electionData.calculateWinner().ifPresentOrElse(
                winner -> System.out.println("The winner is: " + winner),
                () -> System.out.println("No clear winner under the current strategy.")
        );
    }
}
