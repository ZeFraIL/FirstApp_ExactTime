# Class Description: MainActivity

---

## 1. General Information
*   **Class Name:** `MainActivity`
*   **Type:** Activity
*   **Purpose:** This is the main screen of the application where the game takes place. It is responsible for generating a random goal, tracking time, and showing the user's accuracy.
*   **Interaction:** It is started by `StartActivity`. It interacts with the user through on-screen buttons and displays information via a text view.

---

## 2. Variables (Class Fields)

| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `infoTextView` | `TextView` | Displays instructions and game results. | `onCreate`, `stopGame`, `renewButton.onClick` |
| `startButton` | `Button` | Starts the game timer. | `onCreate`, `startGame`, `stopGame` |
| `stopButton` | `Button` | Stops the game and triggers result calculation. | `onCreate`, `startGame`, `stopGame` |
| `renewButton` | `Button` | Resets the game for a new round. | `onCreate`, `startGame`, `stopGame` |
| `targetTimeInSeconds` | `int` | Stores the randomly generated goal time. | `onCreate`, `stopGame`, `renewButton.onClick` |
| `startTime` | `long` | Stores the exact timestamp (in ms) when the game started. | `startGame`, `stopGame` |
| `timer` | `CountDownTimer` | A safety timer that stops the game automatically after 60 seconds. | `startGame`, `stopGame` |

---

## 3. Class Methods

### Method name: `onCreate`
*   **Type:** `protected`
*   **Return value:** `void` (nothing)
*   **Parameters:**
    *   `savedInstanceState` (`Bundle`): Contains data from a previous session (if the activity was recreated).
*   **Description:**
    1.  Sets the visual layout using `setContentView`.
    2.  Links Java variables to XML components using `findViewById`.
    3.  Hides the "Stop" and "Renew" buttons initially.
    4.  Generates the first random target time and displays it.
    5.  Sets up "Click Listeners" for all buttons to define what happens when they are pressed.
*   **When called:** Automatically by the Android system when the Activity is first created.
*   **Important:** This is the initialization phase. If you forget to call `setContentView` or `findViewById`, the app will crash or show a blank screen.

### Method name: `startGame`
*   **Type:** `private`
*   **Return value:** `void`
*   **Parameters:** None
*   **Description:**
    1.  Hides the "Start" and "Renew" buttons.
    2.  Shows the "Stop" button.
    3.  Records the current system time in `startTime` using `System.currentTimeMillis()`.
    4.  Starts a `CountDownTimer` that will force the game to stop if the user doesn't press "Stop" within 60 seconds.
*   **When called:** When the user clicks the "Start" button.

### Method name: `stopGame`
*   **Type:** `private`
*   **Return value:** `void`
*   **Parameters:** None
*   **Description:**
    1.  Cancels the safety `timer` if it's running.
    2.  Calculates `elapsedTime` by subtracting `startTime` from the current system time.
    3.  Compares the user's time with the `targetTimeInSeconds`.
    4.  Formats a result string showing the goal, the result, and the error.
    5.  Updates `infoTextView` with the results.
    6.  Adjusts button visibility (hides "Start"/"Stop", shows "Renew").
*   **When called:** When the user clicks the "Stop" button or when the 60-second timer runs out.

---

## 4. Lifecycle
*   **`onCreate()`**:
    *   **When:** When the app starts the activity.
    *   **Action:** It sets up the UI and prepares the game state.

---

## 5. Interface Interaction (UI)
*   **Elements:** `Button` (3 types), `TextView`.
*   **Linking:** Uses `findViewById(R.id.name)` to connect XML IDs to Java objects.
*   **Events:** `setOnClickListener` is used to handle button taps.

---

## 6. Interaction with Other Components
*   **Entry:** This Activity is opened by `StartActivity`.
*   **Data transfer:** It doesn't currently receive data from other screens, it generates its own random data.

---

## 7. General Logic
1.  **Preparation:** The app picks a random number (e.g., 15 seconds).
2.  **Execution:** The user presses "Start". The app "remembers" the start time.
3.  **Observation:** The user counts silently.
4.  **Completion:** The user presses "Stop". The app subtracts the start time from the current time.
5.  **Feedback:** The app tells the user how close they were.

---

## 8. Simplified Explanation
**"Explanation in simple words"**
Imagine you have a physical stopwatch and a friend asks you to stop it exactly at 10 seconds without looking at the screen. 
1.  `MainActivity` is your friend who gives you the task.
2.  `startTime` is like your friend pressing the button on the stopwatch.
3.  `stopGame` is like your friend checking the watch when you say "Stop" and telling you the difference.
4.  It's a game of "Internal Clock" testing!

---

## 💡 Potential Improvements
*   **Accuracy:** The current logic uses `(long)(difference / 1000.0)`. This rounds down the error to full seconds. For a more challenging game, you could show milliseconds!
*   **Logic Bug:** In `renewButton` click listener, `targetTimeInSeconds` is regenerated, but the logic in `startGame` also has commented out code. It's better to move "generate target" to a separate method to avoid code duplication.
