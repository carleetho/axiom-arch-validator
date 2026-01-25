package io.axiom.core.exception;

public class InvalidCommandArgumentsException extends AxiomException {
    public InvalidCommandArgumentsException(String message) {
        super(message, 1, "Verify command arguments using 'axiom --help'");
    }
}
