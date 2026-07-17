# Playwright + Java + TestNG — API Testing Project (POM Pattern)

A simple, runnable **API automation** project built with:
- **Playwright (Java)** — used here purely for its `APIRequestContext` (no browser is ever launched)
- **TestNG** — test runner, annotations, assertions, suite XML
- **Gson** — converts JSON responses into Java objects (models)
- **Maven** — build/dependency management
- **Page Object Model (POM)**, adapted for APIs (often called a "Service Object" pattern)

It tests the free public practice API **https://reqres.in** — GET, POST, PUT, DELETE on the `/users` resource.

---

## 1. Project structure

```
playwright-api-pom-project/
├── pom.xml                          # Maven build file (dependencies + plugins)
├── testng.xml                       # TestNG suite definition (which tests to run)
├── README.md
└── src
    ├── main/java/com/api
    │   ├── client/
    │   │   └── PlaywrightManager.java     # Creates/closes Playwright + APIRequestContext
    │   ├── pages/
    │   │   └── UserApi.java               # ★ THE "PAGE OBJECT" for the /users endpoint
    │   ├── models/
    │   │   ├── User.java                  # POJO: one user
    │   │   ├── UserListResponse.java      # POJO: GET /users list response
    │   │   ├── SingleUserResponse.java    # POJO: GET /users/{id} response
    │   │   ├── CreateUserResponse.java    # POJO: POST /users response
    │   │   └── UpdateUserResponse.java    # POJO: PUT /users/{id} response
    │   └── utils/
    │       └── ConfigReader.java          # Reads config.properties
    └── test/
        ├── java/com/api
        │   ├── base/
        │   │   └── BaseTest.java          # TestNG setup/teardown, shared across tests
        │   └── tests/
        │       └── UserApiTest.java       # The actual test cases
        └── resources/
            └── config.properties          # base.url, api.key
```

---

## 2. Why POM for an API project?

**Page Object Model** in UI testing means: one class per screen, with methods like
`loginPage.login(user, pass)`, so tests read like plain English and never touch raw
selectors.

There is no "screen" in API testing, so the same idea is applied to **resources**
instead of pages:

| UI POM concept              | API POM concept (this project)          |
|------------------------------|------------------------------------------|
| One class per web page        | One class per API resource (`UserApi` → `/users`) |
| Methods like `clickLogin()`   | Methods like `createUser()`, `deleteUser()` |
| Hides selectors from tests    | Hides URLs, headers, and JSON bodies from tests |
| Test calls `loginPage.login()`| Test calls `userApi.createUser(...)`    |

Look at `UserApiTest.java`: it never writes a URL, header, or raw JSON string. It only
calls readable methods on `userApi` and asserts on the result. All the "how do I talk
to this endpoint" logic lives in one place — `UserApi.java` — so if the API changes,
you fix it in one file instead of hunting through every test.

---

## 3. How each piece works

### `PlaywrightManager` (client layer)
Creates one `Playwright` instance and one `APIRequestContext` — Playwright's object
for sending raw HTTP requests (GET/POST/PUT/DELETE) without opening a browser. It
sets the `baseURL` and default headers (like the `x-api-key` reqres.in requires)
once, so every request automatically includes them.

### `UserApi` (the "page object")
One method per operation on the `/users` resource: `getUsersList`, `getUserById`,
`createUser`, `updateUser`, `deleteUser`. Each method builds the request and returns
Playwright's `APIResponse` object.

### `models/*` (POJOs)
Plain Java classes whose fields match the JSON response structure. Gson uses
reflection to map JSON keys → fields automatically, so tests can work with typed
objects (`user.getEmail()`) instead of raw strings.

### `BaseTest`
Runs once per suite: creates the `PlaywrightManager` and `UserApi` in
`@BeforeSuite`, and disposes them in `@AfterSuite`. Every test class extends this so
setup/teardown code is written exactly once.

### `UserApiTest`
The actual test cases. Each `@Test` method:
1. calls a `userApi` method,
2. parses `response.text()` into a model with Gson,
3. asserts on status code and body fields with TestNG's `Assert`.

### `ConfigReader` + `config.properties`
Centralizes environment values (base URL, API key) in one file instead of
hardcoding them across classes — swap environments by editing one line.

---

## 4. Prerequisites

- Java 11+
- Maven 3.6+
- Internet access (Maven needs to download dependencies the first time, and
  Playwright needs to reach reqres.in)

## 5. How to run

```bash
cd playwright-api-pom-project

# Install dependencies and run all tests (uses testng.xml automatically)
mvn clean test
```

Maven will download Playwright, TestNG, and Gson on first run, compile the project,
and execute `UserApiTest` via `testng.xml`. Test results appear in the console and
also as an HTML/XML report under `target/surefire-reports/`.

To run a single test class directly from an IDE (IntelliJ/Eclipse), just right-click
`UserApiTest.java` → Run — the TestNG plugin picks it up automatically once you
install the TestNG IDE plugin.

## 6. Extending this project

- **Add a new resource** (e.g. `/posts`): create `PostApi.java` in `pages/` the same
  way `UserApi.java` is built, plus matching models.
- **Add authentication**: extend `PlaywrightManager` to fetch/refresh a token and add
  it as a header in `newContext()`.
- **Data-driven tests**: use TestNG's `@DataProvider` to run the same test method
  with multiple input sets.
- **Parallel execution**: TestNG supports parallel test/class/method execution via
  the `parallel` attribute in `testng.xml`.
