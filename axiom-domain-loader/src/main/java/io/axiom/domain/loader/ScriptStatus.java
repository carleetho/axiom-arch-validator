package io.axiom.domain.loader;

/**
 * Status of a script execution.
 */
public enum ScriptStatus {
    /** Script executed and returned 0. */
    SUCCESS,
    /** Script executed but returned non-zero. */
    FAILED,
    /** Script was terminated due to timeout. */
    TIMEOUT,
    /** Technical error during orchestration (e.g. IO error). */
    ERROR
}
