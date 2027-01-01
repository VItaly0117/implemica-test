# Test assignment

Three independent console programs in Java. Only the standard library is used.

Requirements: JDK 17 or newer. No build step is needed; run the commands from this folder.

If the input is invalid, programs 1 and 2 print the reason to standard error and exit with code 1.

## 1. Correct bracket expressions

Source: [src/Brackets.java](src/Brackets.java)

```bash
java src/Brackets.java
```

Reads N from the keyboard and prints the number of correct expressions with N pairs of brackets.

| N | 0 | 1 | 2 | 3 | 4 |
|---|---|---|---|---|---|
| Answer | 1 | 1 | 2 | 5 | 14 |

The answer is the N-th Catalan number. It is computed in N steps with the recurrence
`C(k + 1) = C(k) * 2 * (2k + 1) / (k + 2)`. `BigInteger` is used because the result
does not fit into `long` starting from N = 36.

## 2. Minimum transportation cost

Source: [src/Cities.java](src/Cities.java)

The program reads standard input in the format given in the task. Example:

```bash
java src/Cities.java <<'EOF'
1
4
gdansk
2
2 1
3 3
bydgoszcz
3
1 1
3 1
4 4
torun
3
1 3
2 1
4 1
warszawa
2
2 4
3 1
2
gdansk warszawa
bydgoszcz warszawa
EOF
```

Output:

```
3
2
```

Each query is answered with Dijkstra's algorithm and a priority queue, `O((V + E) log E)`.
The search stops as soon as the destination is reached.

The task does not say what to print when there is no path between two cities; the program prints `-1`.

## 3. Sum of the digits of 100!

Source: [src/FactorialDigits.java](src/FactorialDigits.java)

```bash
java src/FactorialDigits.java
```

Output: `648`
