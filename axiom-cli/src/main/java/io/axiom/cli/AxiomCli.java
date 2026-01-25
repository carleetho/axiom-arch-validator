package io.axiom.cli;

import io.axiom.cli.commands.AuditCommand;
import io.axiom.cli.commands.DiscoverCommand;
import io.axiom.cli.commands.FocusCommand;
import io.axiom.cli.commands.StatusCommand;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.util.concurrent.Callable;

/**
 * CLI entry point for axiom-arch-validator.
 */
@Command(name = "axiom", mixinStandardHelpOptions = true, version = "axiom 1.0.0", description = "AXIOM - BudgetPro Architectural Guardian", subcommands = {
        AuditCommand.class,
        StatusCommand.class,
        FocusCommand.class,
        DiscoverCommand.class
})
public class AxiomCli implements Callable<Integer> {

    @Option(names = { "-v", "--verbose" }, description = "Enable verbose output")
    private boolean verbose;

    public static void main(String[] args) {
        int exitCode = new CommandLine(new AxiomCli()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public Integer call() {
        CommandLine.usage(this, System.out);
        return 0;
    }
}
