# Student Records

Create, search, update and delete records with unique Record IDs in local SQLite storage.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/student-records-android-app/releases/tag/lab-1) &middot; [Build instructions](#build-and-install) &middot; [End-to-end verification](#end-to-end-verification)

## End-to-End Architecture

SQLiteOpenHelper manages database creation and version changes. The adapter binds query results to individual rows.

```mermaid
flowchart TD
    A["Record form"] -->|User Input / Trigger| B["MainActivity validation"]
    B -->|Validation & Processing| C["DatabaseHelper and SQLite"]
    C -->|Persistence / System Output| D["StudentAdapter and RecyclerView"]
    classDef input fill:#dbeafe,stroke:#2563eb,color:#172554
    classDef core fill:#f1f5f9,stroke:#475569,color:#0f172a
    classDef result fill:#ccfbf1,stroke:#0f766e,color:#134e4a
    class A input
    class B,C core
    class D result
```

## Annotated UI Walkthrough

Each numbered red circle highlights the interactive component and its role in the end-to-end flow.
| Annotated Screen | Result State |
|---|---|
| ![SQLStudentRecords annotated](docs/SQLStudentRecords-annotated.png) | Verified on Android 14 emulator |

| Step | Component | Behavior |
|---|---|---|
| **1** | Record Form | Captures Name, unique Record ID, Department, and Email with validation. |
| **2** | Save to SQLite | Inserts or updates the record in SQLiteOpenHelper with duplicate-ID checks. |


## Build and install

Use JDK 21, Android Studio and an Android SDK. Install the SDK platform listed below, accept its licenses and set ANDROID_HOME. Gradle downloads dependencies on the first build. No API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| app | `com.lab.studentrecords` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/student-records-android-app.git
cd student-records-android-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows use `gradlew.bat` instead of `./gradlew`. Connect one test device or boot an emulator before running adb. Locally generated debug keys can differ from the release key. Uninstalling a mismatched build removes its local data.

## End-to-End Verification

Save a record with Name Iris, Record ID REC-404, department Systems and iris@example.org. Search for REC-404, edit the department, restart and verify the change. Delete only the test row and check duplicate ID handling separately.

### Verification Checklist

Record the Android API level, granted permissions, test inputs, expected result, and observed result. Repeat after restarting the activity to confirm state persistence. Distinguish a denied permission or unavailable sensor from a logic error. Gradle reports `NO-SOURCE` when a module has no unit tests.

### Source Provenance

Reconstructed from the standalone Android APK using its Java bytecode and layout resources, with build files and manifest recreated cleanly.

Debug builds are provided for local testing and verification.
