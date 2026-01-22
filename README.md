# AXIOM-ARCH-VALIDATOR

A deterministic domain architecture validator that validates codebases against explicitly declared axioms.

## Overview

AXIOM-ARCH-VALIDATOR is a static analysis tool designed to enforce architectural constraints through explicit, canonical axioms. Unlike tools that infer or assume architectural patterns, AXIOM requires all validation rules to be explicitly declared as axioms before validation can occur. This ensures deterministic, reproducible validation results that align with your domain's architectural requirements.

## Core Principles

### Out-of-Process Validation
AXIOM runs as a separate process, analyzing your codebase without embedding into your application runtime. This ensures validation does not impact application performance or behavior.

### No Inference, No Assumption
AXIOM does not infer architectural patterns or make assumptions about your codebase structure. Every validation rule must be explicitly declared as an axiom. If an axiom is not declared, AXIOM will not validate against it.

### Canonical Axioms Required
All architectural constraints must be defined as canonical axioms before validation. These axioms serve as the single source of truth for what constitutes valid architecture in your domain.

### Static Analysis Only
AXIOM performs static analysis of your source code. It does not execute your code, modify your codebase, or require runtime instrumentation.

## What AXIOM is NOT

- **Not a runtime framework**: AXIOM does not embed into your application or modify runtime behavior.
- **Not a code generator**: AXIOM does not generate, modify, or transform your source code.
- **Not an inference engine**: AXIOM does not infer patterns or make assumptions about your architecture.
- **Not an auto-remediation tool**: AXIOM reports violations but does not automatically fix code.

## High-Level Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                      CLI Interface                           │
│                    (axiom-cli)                              │
└───────────────────────┬─────────────────────────────────────┘
                         │
         ┌───────────────┼───────────────┐
         │               │               │
┌────────▼──────┐ ┌──────▼──────┐ ┌──────▼──────────┐
│ Domain Loader │ │   Repo     │ │   Core Engine   │
│               │ │ Connector  │ │                 │
│ (axioms,      │ │            │ │ (validation     │
│  roadmap,     │ │ (filesystem│ │  logic)         │
│  rules)       │ │  / Git)    │ │                 │
└───────────────┘ └────────────┘ └─────────────────┘
         │               │               │
         └───────────────┴───────────────┘
                         │
              ┌──────────▼──────────┐
              │   Source Codebase   │
              │   (to validate)     │
              └─────────────────────┘
```

### Components

- **axiom-cli**: Command-line interface for invoking validation
- **axiom-core**: Core validation engine with deterministic domain validation logic
- **axiom-domain-loader**: Loads Domain Packs containing axioms, roadmap, and rules
- **axiom-repo-connector**: Reads source code from local filesystem or Git repositories
- **axiom-dist**: Distribution module that assembles a runnable fat-jar

## CLI-First Orientation

AXIOM is designed as a CLI-first tool, making it easy to integrate into CI/CD pipelines, pre-commit hooks, and development workflows. The primary interface is the command-line, ensuring compatibility with automation and scripting.

## Domain Packs

AXIOM supports Domain Packs, which are collections of axioms, roadmaps, and validation rules specific to a domain. Domain Packs allow you to:

- Define canonical axioms for your domain
- Specify architectural roadmaps
- Declare validation rules that enforce these axioms

**Reference Domain**: BudgetPro serves as a reference implementation demonstrating how Domain Packs structure axioms and validation rules.

## Building

```bash
mvn clean install
```

This will build all modules and create a runnable fat-jar in the `axiom-dist` module.

## Usage

```bash
java -jar axiom-dist/target/axiom-dist-1.0.0-SNAPSHOT.jar [options]
```

## Requirements

- Java 17 or higher
- Maven 3.6 or higher

## License

MIT License - see [LICENSE](LICENSE) file for details.

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines on contributing to this project.

## Code of Conduct

This project adheres to the Contributor Covenant Code of Conduct. See [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md) for details.
