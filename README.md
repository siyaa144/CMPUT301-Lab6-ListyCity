# ListyCity (CMPUT 301 Lab 6)

An Android app (Java) from CMPUT 301 at the University of Alberta. The lab focus is
**unit testing with JUnit** and **documenting code with Javadoc**, using a simple list of
Canadian cities.

## What's in it

| File | Purpose |
|---|---|
| `app/src/main/java/com/example/listycity/City.java` | A city with a name and province; sorts alphabetically by name (`Comparable`) |
| `app/src/main/java/com/example/listycity/CityList.java` | The list model: `add` (rejects duplicates), `getCities` (sorted), `hasCity`, `delete` (throws if the city isn't in the list), `countCities` |
| `app/src/test/java/com/example/listycity/CityListTest.java` | 7 JUnit tests: adding, duplicate rejection, sorting, finding, deleting and counting cities, including the exception cases |
| `MainActivity.java` | The Android entry point |

Every public method in `City` and `CityList` has Javadoc comments.

## Run it

Open the project in **Android Studio** (compile SDK 36, min SDK 24). Run the app on an
emulator, or run the unit tests:

```bash
./gradlew test
```
