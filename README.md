**ImproMission** ✨  
**Smart Notification-Driven Task Manager**

Transform notifications into actionable goals! ImproMission lets you create custom automation scripts (currently via code) that generate tasks whenever specific app/service/device notifications are detected.

**Example**:  
`Email from client → "Review project brief" task`  
`Fitness tracker reminder → "Evening workout" goal`

---

### Current Features ✔️

- **Local user accounts**
    - Sign up with login, email and password
    - Sign in with login and password
    - Passwords are stored only as salted SHA-256 hashes
    - Session is saved on the device between launches
- **Personal notes**
    - Each user has their own notes list in the local Room database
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

Use JDK 17 or newer (Android Studio JBR works well):

```bash
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
./gradlew :app:assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

---

### Roadmap 🚀

- **No-code scenario builder** (UI for rules/triggers)
- **Priority tagging & smart task sorting**
- **Calendar screen**

---

**Vision**: Automate routine planning by leveraging context from your digital ecosystem.

---

_(Project in active development — stay tuned for updates!)_

---

Let your notifications _work for you_ — not the other way around. 🔔→✅
