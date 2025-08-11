package src.cli;

public class ArgsParser {

    /** Joins args from a starting index into one string separated by spaces. */
    public static String joinFromIndex(String[] args, int startIndex) {
        if (args == null || args.length <= startIndex) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = startIndex; i < args.length; i++) {
            if (i > startIndex) sb.append(' ');
            sb.append(args[i]);
        }
        return sb.toString();
    }
}
