# Embeddium Java Crash Fix

Stops a Java bug from crashing the game in Embeddium's chunk code, for Forge 1.20.1.

Java 17.0.14 and later can crash while optimizing the methods that copy chunk sections for Embeddium. The crash log
(`hs_err_pid*.log`) then names `ClonedChunkSectionCache::acquire`, `ClonedChunkSectionCache::clone` or
`ClonedChunkSection::<init>` under "Current CompileTask". This mod tells Java not to use its optimizing compiler on those
methods. It needs no launch options, and does nothing on Java versions without the bug.

## Building

Needs JDK 25 for Gradle (other JDKs are downloaded as needed).

```
./gradlew dist          # the jar into dist/
```
