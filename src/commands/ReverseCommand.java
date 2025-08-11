package src.commands;

public class ReverseCommand {
    public void run(String input) {
        if (input == null || input.isEmpty()) {
            System.out.println("Usage: reverse <text>");
            return;
        }
        StringBuilder sb = new StringBuilder(input);
        System.out.println(sb.reverse().toString());
    }
}
