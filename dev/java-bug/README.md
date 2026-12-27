# Reproducing the Java bug

`Mini` crashes Java 21.0.7 on every run while C2 compiles `Mini.victim`; 21.0.4 runs it fine. `Fixed` runs the same code
with this mod's kind of compiler rule and doesn't crash. `Bare` is the control: it only starts the management service.
Java 17 has the same faulty line, but `Mini` doesn't trigger it there.

```
javac Mini.java Fixed.java Bare.java
java Mini
java Fixed
```
