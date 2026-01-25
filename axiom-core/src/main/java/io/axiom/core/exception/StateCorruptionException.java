package io.axiom.core.exception;

public class StateCorruptionException extends AxiomException {
    public StateCorruptionException(String path, Throwable cause) {
        super("State file corrupted: " + path, cause, 0, "Try deleting .axiom/bitacora.json to reset state");
    }
}
