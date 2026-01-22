# Contributing to AXIOM-ARCH-VALIDATOR

Thank you for your interest in contributing to AXIOM-ARCH-VALIDATOR! This document outlines important guidelines for contributing to this project.

## Core Philosophy

AXIOM-ARCH-VALIDATOR is built on the principle of deterministic, canonical validation. To maintain this principle, certain aspects of the project are intentionally frozen.

## What Can Be Contributed

We welcome contributions in the following areas:

### CLI and User Interface
- Command-line interface improvements
- Output formatting and reporting
- User experience enhancements
- Documentation and help text

### Connectors and Integrations
- New repository connectors (beyond filesystem and Git)
- Integration with CI/CD platforms
- IDE plugins and extensions
- Build tool integrations

### Peripheral Features
- Performance optimizations
- Error handling improvements
- Logging and debugging tools
- Test utilities and frameworks

## What Cannot Be Contributed

### Core Axioms and Validation Behavior
**The core axioms and validation behavior are canonically frozen.** This means:

- Changes to the core validation engine logic are not accepted
- Modifications to how axioms are interpreted are not accepted
- Changes to the deterministic validation algorithm are not accepted

These restrictions ensure that AXIOM maintains its core principle: deterministic validation based on explicitly declared canonical axioms.

### Auto-Remediation
**Auto-remediation contributions are not allowed.** AXIOM is a validation tool, not a code modification tool. Contributions that attempt to:

- Automatically fix code violations
- Generate code to resolve violations
- Transform or modify source code

will not be accepted.

## Development Setup

1. Fork the repository
2. Clone your fork: `git clone https://github.com/your-username/axiom-arch-validator.git`
3. Create a branch: `git checkout -b feature/your-feature-name`
4. Make your changes
5. Ensure tests pass: `mvn clean test`
6. Commit your changes: `git commit -m "Add feature: description"`
7. Push to your fork: `git push origin feature/your-feature-name`
8. Open a Pull Request

## Code Style

- Follow Java coding conventions
- Use meaningful variable and method names
- Add Javadoc comments for public APIs
- Ensure all tests pass before submitting

## Pull Request Process

1. Ensure your PR addresses an area where contributions are welcome
2. Include a clear description of what the PR does
3. Reference any related issues
4. Ensure all CI checks pass
5. Be responsive to review feedback

## Questions?

If you're unsure whether a contribution would be appropriate, please open an issue to discuss it before submitting a pull request. We're happy to help guide contributions that align with the project's goals.

Thank you for contributing to AXIOM-ARCH-VALIDATOR!
