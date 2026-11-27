# Event-Driven Programming (Java / JavaFX)

| Folder | Topic |
|---|---|
| `week07-javafx-events` | Event filters/handlers, mouse & key events, drag and drop, custom events |
| `week08-javafx-bindings` | Properties, listeners, unidirectional/bidirectional bindings, reactive form |
| `week09-async-javafx` | UI freezing, `Task`, progress binding, `Service` |
| `week10-university-system` | Capstone: MySQL + Task + ScheduledExecutorService + bindings |

## Requirements
JDK 17+, Maven 3.8+. (Week 10 also needs MySQL.)

## Running a demo
Each folder has a default main class. Run any other one with `-Dmain.class`:

```
cd week07-javafx-events
mvn javafx:run                                         # EventPropagationDemo
mvn javafx:run -Dmain.class=com.example.DragDropDemo
```
Classes: Week 7 `EventPropagationDemo, MouseKeyDemo, DragDropDemo, CustomEventDemo`;
Week 8 `ListenerDemo, UnidirectionalDemo, BidirectionalDemo, ReactiveFormApp`;
Week 9 `FreezeDemo, TaskDemo, ProgressDemo, ServiceDemo`.

## Week 10 setup
1. Run `week10-university-system/schema.sql` in MySQL Workbench.
2. Set your password as an environment variable (do NOT hard-code it):
   - PowerShell: `$env:DB_PASSWORD="your_password"`
   - macOS/Linux: `export DB_PASSWORD=your_password`
3. `cd week10-university-system && mvn javafx:run`
