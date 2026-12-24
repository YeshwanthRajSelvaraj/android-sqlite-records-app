# Student Records

Create, search, update and delete records with unique Record IDs in local SQLite storage.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/android-sqlite-records-app/releases/tag/lab-1) &middot; [Architecture](#end-to-end-architecture) &middot; [Tech stack](#tech-stack) &middot; [Build and install](#build-and-install)

## End-to-End Architecture

SQLiteOpenHelper manages database creation and version changes. The adapter binds query results to individual rows.

```mermaid
flowchart LR
    subgraph UI["Presentation Layer"]
        Form["Record Form & Search Bar"]
        RV["RecyclerView + StudentAdapter"]
    end
    subgraph Data["SQLite Persistence Layer"]
        MA["MainActivity Validator"]
        DB["DatabaseHelper (SQLiteOpenHelper)"]
        SQL["SQLite DB (Unique Record ID)"]
    end
    Form --> MA --> DB --> SQL
    SQL --> DB --> RV
```

## Tech Stack

| Layer | Technology |
|---|---|
| **Language** | Java 21 |
| **UI Framework** | XML + Material Components + RecyclerView |
| **Core APIs & Libraries** | SQLiteOpenHelper, Parameterized CRUD Queries, Live Search Filter |
| **Build System** | Gradle Kotlin DSL + JDK 21 |

## Annotated UI Walkthrough

Each numbered red circle highlights the interactive component and its role in the end-to-end flow.
| Annotated Screen | Result State |
|---|---|
| ![SQLStudentRecords annotated](docs/SQLStudentRecords-annotated.png) | Verified on Android 14 emulator |

| Step | Component | Behavior |
|---|---|---|
| **1** | Record Form | Captures Name, unique Record ID, Department, and Email with validation. |
| **2** | Save to SQLite | Inserts or updates the record in SQLiteOpenHelper with duplicate-ID checks. |


## Build and Install

Use **JDK 21**, Android Studio, and an Android SDK with the target platform installed. Gradle downloads dependencies automatically on the first build, and no API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| `app` | `com.lab.studentrecords` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/android-sqlite-records-app.git
cd android-sqlite-records-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows, use `gradlew.bat` instead of `./gradlew`. Connect a physical device or boot an emulator before running `adb`.

## End-to-End Verification

Save a record with Name Iris, Record ID REC-404, department Systems and iris@example.org. Search for REC-404, edit the department, restart and verify the change. Delete only the test row and check duplicate ID handling separately.

### Verification Checklist

- Record the Android API level, granted runtime permissions, test inputs, expected outcome, and observed behavior.
- Restart the activity or process to confirm state persistence where applicable.
- Distinguish denied permissions or unavailable emulator sensors from application logic errors.

### Source Provenance

Reconstructed from the standalone Android APK using its bytecode and layout resources, with Gradle build files and manifests recreated cleanly.

Debug builds are provided for local testing and verification.

---

If you find this project useful, please consider giving it a ⭐ star!
