**Alerck** ✨  
**Smart Notification-Driven Task Manager**

Transform notifications into actionable goals! Alerck lets you create custom automation scripts (currently via code) that generate notes whenever specific app/service/device notifications are detected.

**Example**:  
`Email from client → "Review project brief" note`  
`Fitness tracker reminder → "Evening workout" goal`

---

### Repository Structure 📁

```
Alerck/
├── frontend/   # Android app (Kotlin)
├── backend/    # Server side (planned)
├── db/         # Database layer (planned)
├── .gitignore
└── README.md
```

- `frontend/` — the Android client. All current code lives here.
- `backend/` — reserved for the server side. Not implemented yet, see its README.
- `db/` — reserved for the database layer. Not implemented yet, see its README.

---

### Current Features ✔️

- **Local user accounts**
    - Sign up with login, email and password
    - Sign in with login and password
    - Passwords are stored only as salted SHA-256 hashes
    - Session is saved on the device between launches
- **Personal notes**
    - Each user has their own notes list in the local Room database
    - The first line of a note is its title and is shown as a bold card header
    - Reactive note editor: a note is created on the first typed character and saved on every change
    - Swipe on a card to delete a note
- **System-wide notification tracking**
    - Incoming notifications are saved to the local database
    - Notifications are not tied to users
- **Code-based scenario setup** (e.g., regex filters, time triggers)
    - Telegram message rule: a message starting with `#123` creates a note
- **Black-green dark design** and Russian interface

### Tech Stack 🛠️

- Kotlin, Android SDK (minSdk 24, targetSdk 34)
- Room for local storage
- ViewModel + LiveData
- Navigation Component, RecyclerView
- Jetpack Compose for the account screens

### Build 🔧

Go to the `frontend` folder and use JDK 17 or newer (Android Studio JBR works well):

```bash
cd frontend
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
./gradlew :app:assembleDebug
```

The debug APK is written to `frontend/app/build/outputs/apk/debug/app-debug.apk`.

---

### Roadmap 🚀

- **Backend and database layers** (see `backend/` and `db/`)
- **No-code scenario builder** (UI for rules/triggers)
- **Priority tagging & smart task sorting**
- **Calendar screen**

---

**Vision**: Automate routine planning by leveraging context from your digital ecosystem.

---

_(Project in active development — stay tuned for updates!)_

---

Let your notifications _work for you_ — not the other way around. 🔔→✅
