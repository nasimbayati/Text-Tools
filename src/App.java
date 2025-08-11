package src;

import src.cli.ArgsParser;
import src.commands.ReverseCommand;
import src.commands.UpperCommand;
import src.commands.LowerCommand;
import src.commands.CountCommand;

public class App {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java -cp bin src.App <command> [text]");
            System.out.println("Commands: reverse, upper, lower, count");
            return;
        }

        String command = args[0].toLowerCase();
        String input = ArgsParser.joinFromIndex(args, 1); // join the rest as one string

        switch (command) {
            case "reverse":
                new ReverseCommand().run(input);
                break;
            case "upper":
                new UpperCommand().run(input);
                break;
            case "lower":
                new LowerCommand().run(input);
                break;
            case "count":
                new CountCommand().run(input);
                break;
            default:
                System.out.println("Unknown command: " + command);
        }
    }
}
