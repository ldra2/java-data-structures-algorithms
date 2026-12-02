# Java Data Structures, Algorithms & GUI Projects

**Author:** Luis Daniel Reyes Arias  
**Courses:** UMGC CMSC 215 & CMSC 315  
**Tech Stack:** Java, JavaFX, Swing, OOP, Data Structures & Graph Algorithms

## Included Projects

| Folder | Project | Key Concepts |
| :--- | :--- | :--- |
| `01-delimiter-matcher/` | Java Source Delimiter Validator | `Stack<Character>`, file parsing, string/comment skipping (`Project1.java`, `CodeReader.java`) |
| `02-student-honor-society/` | Student & Honor Society Eligibility | Inheritance (`Student`, `Graduate`, `Undergraduate`), file I/O, GPA threshold filtering |
| `03-nlp-text-analyzer/` | Word Frequency & Sentiment Analyzer | Tokenization, stop-word filtering, `Map` sorting, sentiment scoring (`Main.java`, `NLPUtility.java`) |
| `04-road-trip-cost-estimator/` | Road Trip Cost Estimator GUI | Java Swing (`JFrame`), unit conversions (`miles/km`, `gal/liter`), input validation (`TripCost.java`) |
| `05-time-interval-checker/` | Time Interval Overlap Checker GUI | `GridBagLayout`, custom `InvalidTime` exception, `Comparable` interval checks (`Interval.java`, `Time.java`) |
| `06-graph-traversal-visualizer/` | Interactive Graph Traversal Visualizer | JavaFX (`GraphPane`, `Graph`, `Vertex`), interactive edge creation, DFS/BFS traversal, cycle & connectivity checks |
| `07-bst-non-leaves/` | Binary Search Tree (Non-Leaf Counter) | Generic `BST<E>` implementation, recursive tree traversal, and `getNumberOfNonLeaves()` (`FindNonLeaves.java`) |

## How to Run (CLI Example)

```bash
# Example: Delimiter Matcher
cd 01-delimiter-matcher
javac -d bin src/*.java
java -cp bin Project1
```

> For `06-graph-traversal-visualizer`, compile and run with the JavaFX SDK matching your JDK 21 installation.
