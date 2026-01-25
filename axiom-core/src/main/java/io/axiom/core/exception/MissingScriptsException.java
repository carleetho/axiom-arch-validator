package io.axiom.core.exception;

public class MissingScriptsException extends AxiomException {
    public MissingScriptsException(String message) {
        super(message, 1, "Ensure the 'scripts/' directory contains required validation scripts");
    }
}
