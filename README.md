# Clojure & GraalVM Native Binary Template

This template demonstrates how to compile a Clojure application into a standalone native executable using **GraalVM** and package it into minimal Docker containers (scratch and distroless).

## Prerequisites

- **Clojure CLI** (v1.12.5 or higher)
- **GraalVM** (optional, only required if compiling locally without Docker)
- **Docker** (required for building Linux native binaries and container images)

## Building the Native Binary

### 1. Local Compile
Compile the application into a standalone OS-specific native binary using your local GraalVM `native-image` tool:

```bash
clojure -T:native
# Run the binary:
./target/small-binary
```

### 2. Linux Compile (via Docker)
If you don't have GraalVM installed locally or want to compile a Linux native executable (e.g. from macOS/Windows), run the compilation inside a GraalVM Docker container:

```bash
clojure -T:native-linux
# The output executable is located at target/small-binary-linux
```

## Packaging Small Container Images

Once compiled, you can wrap the native binary into a minimal Docker container.

### 1. Scratch Container (~10MB)
A hyper-minimal container image built on `scratch` containing only the binary itself:

```bash
# Build the container image:
clojure -T:container-scratch

# Run the container:
docker run --rm small-binary-scratch
```

### 2. Distroless Container (~30MB)
A minimal container image built on Google's `distroless/cc-debian12`, which is ideal for production as it includes basic runtime dependencies, glibc, and SSL certificates:

```bash
# Build the container image:
clojure -T:container-distroless

# Run the container:
docker run --rm small-binary-distroless
```

## How It Works

- **[deps.edn](file:///home/rg/code/clj/small-binary/deps.edn)**: Declares dependencies and tasks. Includes `com.github.clj-easy/graal-build-time` to configure build-time execution for Clojure classes.
- **[build.clj](file:///home/rg/code/clj/small-binary/build.clj)**: Coordinates compiling the Clojure source into an Uberjar, calling `native-image` with correct flags (like `--no-fallback`), and building the Docker images.
- **[Containerfile.scratch](file:///home/rg/code/clj/small-binary/Containerfile.scratch) / [Containerfile.distroless](file:///home/rg/code/clj/small-binary/Containerfile.distroless)**: Configuration files for packaging the native binary into their respective minimal container environments.

## License

Copyright © 2026 Roman Gerasimov

Distributed under the [Eclipse Public License 2.0](https://www.eclipse.org/legal/epl-2.0)
