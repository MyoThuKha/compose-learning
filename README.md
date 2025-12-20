<img src="app.png" alt="App Screenshot" width="200"/>


## Compose Name List App

This branch demonstrates a **simple Jetpack Compose app** that manages a list of names.

### 📌 What this app does
- Displays a list of names
- Allows the user to type a name into a text field
- Adds the typed name to the list when the **Add** button is clicked
- Updates the UI automatically using Compose state

### 🎯 Learning goals
This branch focuses on learning and practicing:
- Jetpack Compose basics
- State and recomposition
- Handling user input with `TextField`
- Updating a list dynamically
- Basic layout composables (`Column`, `Row`, `LazyColumn`)
- Unidirectional data flow in Compose

### 🧠 Key concepts used
- `remember` / `mutableStateOf`
- `mutableStateListOf`
- `TextField`
- `Button`
- `LazyColumn` and `items`
- Simple event handling (`onClick`, `onValueChange`)
- Edge-to-Edge

### 🧪 App behavior
1. User enters a name in the text field
2. User taps **Add**
3. The name is appended to the list
4. The list re-renders automatically

### 📂 Branch purpose
This branch exists as part of a **learning-by-branch** approach.  
Each branch in this repository represents concepts learned from tutorials, courses, or experiments.

> This code is for learning purposes and is not intended to be production-ready.

### 🚀 Possible improvements
- Prevent empty input
- Remove names from the list
- Handle duplicate names
- Add basic animations
- Move state to a ViewModel
