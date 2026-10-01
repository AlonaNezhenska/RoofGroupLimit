# 🏙️ Roof Terrace Group Limit

Simulates a roof terrace with a capacity limit. Groups arrive (`enter k`) and leave (`leave k`); a group is only let in if **everyone** in it fits. The program counts how many groups were turned away.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Stack](https://img.shields.io/badge/Technique-Simulation%20with%20a%20stack-blueviolet?style=flat-square)

## 🧠 Approach

- The terrace is modelled as a `Stack`, one entry per person.
- On `enter`, people are pushed until the limit is hit. If the whole group did not fit, the partial entry is rolled back and the group is counted as refused, which keeps the all or nothing rule atomic.
- On `leave`, people are popped, never going below zero.

## 📥 Example

```
Input              Output
5 4                1
enter 3
enter 3
leave 2
enter 2
```

## ⏱️ Complexity

O(total people moved) time and O(limit) space. Tracking a single occupancy counter would make each event O(1).

## ▶️ Run it

```bash
javac src/Main.java -d out && java -cp out Main < input.txt
```
