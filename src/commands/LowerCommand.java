package src.commands;

public class LowerCommand {
    public void run(String input) {
        if (input == null || input.isEmpty()) {
            System.out.println("Usage: lower <text>");
            return;
        }
        System.out.println(input.toLowerCase());
    }
}
