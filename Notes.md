## 1. Why does Compose recommend a single-Activity architecture?

Jetpack Compose recommends a single-Activity architecture because navigation between screens becomes easier and more efficient using composable destinations instead of multiple activities. It also improves state management and UI consistency.

---

## 2. What does “unidirectional data flow” mean in your Cupcake flow?

Unidirectional data flow means data moves in one direction:
- State flows from ViewModel to UI
- User actions flow from UI to ViewModel

This makes the app easier to manage and debug.

---

## 3. How does ViewModel help with screen rotation?

ViewModel survives configuration changes such as screen rotation. It keeps UI data like selected quantity, flavor, and pickup date without losing information.