package src.commands;

public class CountCommand {
    public void run(String input) {
        if (input == null) input = "";
        int chars = input.length();

        // count words as sequences separated by whitespace
        String trimmed = input.trim();
        int words = trimmed.isEmpty() ? 0 : trimmed.split("\\s+").length;

        // non-space characters (simple: remove whitespace)
        int nonSpaceChars = input.replaceAll("\\s+", "").length();

        System.out.println("words=" + words + " chars=" + chars + " nonSpace=" + nonSpaceChars);
    }
}
