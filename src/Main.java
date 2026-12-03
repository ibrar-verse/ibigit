import core.Repository;
import ui.IbigitGUI;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) throws Exception {
        // Launch GUI if no command is given or user types "ibigit gui"
        if (args.length == 0 || args[0].equalsIgnoreCase("gui")) {
            SwingUtilities.invokeLater(() -> new IbigitGUI());
            return;
        }

        // Load saved repository state from .ibigit/state.ser
        Repository repo = Repository.load();
        String command = args[0].toLowerCase();

        switch (command) {
            case "init" -> {
                repo.init();
                repo.save();
            }
            case "add" -> {
                if (args.length < 2) {
                    System.out.println("Usage: ibigit add <filename>");
                } else {
                    repo.add(args[1]);
                    repo.save();
                }
            }
            case "commit" -> {
                if (args.length < 2) {
                    System.out.println("Usage: ibigit commit \"your message\"");
                } else {
                    repo.commit(args[1]);
                    repo.save();
                }
            }
            case "branch" -> {
                if (args.length < 2) {
                    System.out.println("Usage: ibigit branch <branch-name>");
                } else {
                    repo.branch(args[1]);
                    repo.save();
                }
            }
            case "checkout" -> {
                if (args.length < 2) {
                    System.out.println("Usage: ibigit checkout <branch-name>");
                } else {
                    repo.checkout(args[1]);
                    repo.save();
                }
            }
            case "merge" -> {
                if (args.length < 2) {
                    System.out.println("Usage: ibigit merge <branch-name>");
                } else {
                    repo.merge(args[1]);
                    repo.save();
                }
            }
            case "log" -> repo.log();
            case "help" -> printHelp();
            default -> {
                System.out.println("Unknown command: " + command);
                printHelp();
            }
        }
    }

    private static void printHelp() {
        System.out.println("Ibigit Commands:");
        System.out.println("  ibigit init                Initialize a new repository");
        System.out.println("  ibigit add <file>          Stage a file");
        System.out.println("  ibigit commit \"msg\"        Commit staged files");
        System.out.println("  ibigit branch <name>       Create a new branch");
        System.out.println("  ibigit checkout <name>     Switch to a branch");
        System.out.println("  ibigit merge <name>        Merge a branch into current branch");
        System.out.println("  ibigit log                 View commit history");
        System.out.println("  ibigit gui                 Launch the desktop GUI");
    }
}