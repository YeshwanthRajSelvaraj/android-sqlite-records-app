## Annotated UI Walkthrough

Each numbered red circle highlights the interactive component and its role in the end-to-end flow.
| Annotated Screen | Result State |
|---|---|
| ![SQLStudentRecords annotated](docs/SQLStudentRecords-annotated.png) | Verified on Android 14 emulator |

| Step | Component | Behavior |
|---|---|---|
| **1** | Record Form | Captures Name, unique Record ID, Department, and Email with validation. |
| **2** | Save to SQLite | Inserts or updates the record in SQLiteOpenHelper with duplicate-ID checks. |

