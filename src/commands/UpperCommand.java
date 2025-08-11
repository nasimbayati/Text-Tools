package src.commands;

public class UpperCommand {
    public void run(String input) {
        if (input == null || input.isEmpty()) {
            System.out.println("Usage: upper <text>");
            return;
        }
        System.out.println(input.toUpperCase());
    }
}
