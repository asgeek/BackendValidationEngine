# Build Log — Data-Driven Backend Validation Engine

**Project:** Project 1 of 4 — Data-Driven Backend Validation Engine
**Career path:** QA Automation Engineer / SDET
**Kept by:** Nadeesha Wickramasinghe
**Purpose of this log:** My weekly notes while building my first real coding
project. I write down what I did, the concepts I had to actually learn (not just
copy), where I got stuck, and the AI prompts that helped. The plan said to
document about 2 concepts per work session, so I am trying to do that here.

> Note for me: I am keeping every "concept" entry in my own words. If I cannot
> explain it here without looking it up again, I did not really learn it yet.

---

## Week 1 (Mar 30 – Apr 5) — Milestone 1: Environment Setup & Repo Init

**What I did**
- Installed JDK 17, IntelliJ IDEA Community, MySQL 8 + Workbench, and Git.
- The PATH thing took me almost an hour. `java -version` worked but
  `javac -version` said command not found, which confused me because I thought
  they came together.
- Made my project folder `BackendValidationEngine`, ran `git init`, and added
  the `.gitignore` from the plan.
- First commit: `chore: add gitignore for java and maven`.

**Concepts documented**
1. **JDK vs JRE.** The JRE only runs Java. The JDK includes the compiler
   (`javac`) so it can also build code. That is why `java` worked but `javac`
   did not at first — my PATH was pointing at a runtime, not the full kit.
2. **What a `.gitignore` is.** It is a list of files Git should never track.
   We ignore `*.class` (compiled output) and `target/` (Maven build folder)
   because they are generated, and IDE folders like `.idea/` because they are
   personal to my machine, not the project.

**Where I got stuck**
- Environment variables on Windows. I did not understand the difference between
  "User" and "System" variables.

**AI prompt that helped**
> "I am trying to install JDK 17 on Windows 11, but when I type `java -version`
> in the terminal it says 'command not found'. How do I correctly set my
> Environment Variables?"

That worked because I gave it my OS, the version, and the exact error. When I
first just typed "java isn't working" it gave me a generic answer that did not
help at all.

**Sunday self-check**
- Did I hit 3 commits this week? No, only 1. M1 is mostly installing, so that is
  expected per the plan.
- Did I understand it or just make it work? Understood the PATH issue after the
  fact.
- On pace? Yes.
- One thing to figure out next week: how Jira tickets should actually be
  structured.

---

## Week 2 (Apr 6 – Apr 12) — Milestone 2 (Jira) + Milestone 3 start (Schema)

**What I did**
- Set up a free Jira Cloud account and made a Kanban project "Backend QA Engine".
- Wrote 3 test case tickets based on my internship manual tests. Example:
  "Verify that when an Admin approves a user, the status column in the Users
  table changes from PENDING to ACTIVE."
- Started Milestone 3: wrote `schema.sql` to create `qa_test_db` and the `Users`
  table, ran it in Workbench, and committed it
  (`feat: create database schema and users table`).

**Concepts documented**
3. **A good test case is reproducible.** My internship tickets were too vague.
   A real test case needs preconditions, exact steps, and an expected result so
   a developer can reproduce it without asking me anything.
4. **Primary Key.** I made `id` the primary key. It uniquely identifies each row
   and cannot be null or duplicated. That is what lets me later say "user #1"
   and the database knows exactly which row I mean.

**Where I got stuck**
- I almost forgot `USE qa_test_db;` before creating the table and Workbench
  threw "No database selected". Small thing but it stopped me for a bit.

**AI prompt that helped**
> "Act as a Senior QA Manager. Review this test case for clarity and
> completeness. Would a developer be able to reproduce this without asking me
> follow-up questions?"

It pointed out I never said what the starting state of the user was. I had
assumed it. That is exactly the kind of thing that causes back-and-forth at work.

**Sunday self-check**
- Commits this week: 1 so far (schema). Behind the 3 target but Jira work does
  not produce commits, so the plan expected that.
- Understood vs copied: understood the primary key part well.
- On pace? Roughly.
- Next week: finish the SQL validation queries.

---

## Week 3 (Apr 13 – Apr 19) — Milestone 3: SQL Validation

**What I did**
- Wrote `seed.sql` to insert 3 mock users all with status PENDING.
- Wrote `queries.sql`: an UPDATE that flips user #1 to ACTIVE, then a SELECT to
  read the status back.
- Ran both in Workbench and confirmed the SELECT returns ACTIVE.
- Committed `test: add seed data and validation queries`.

**Concepts documented**
5. **DDL vs DML.** DDL (like CREATE TABLE) defines structure. DML (INSERT,
   UPDATE, SELECT) works with the data inside. My schema.sql is DDL, my seed and
   queries are DML.
6. **The SELECT is my future assertion.** The SELECT that returns ACTIVE is the
   exact query my Java code will run later. The whole project is really just
   "run this SELECT from Java and check it equals what I expected."

**Where I got stuck**
- Not really stuck this week. SQL felt closer to what I knew from theory.

**Sunday self-check**
- Commits: 1 (but this milestone only targeted a few). The main branch now has
  my 3 foundation commits, which feels like a real milestone done.
- Understood: yes, the DDL/DML split finally clicked.
- On pace? Yes.
- Next week: connect Java to MySQL. This is the part I am nervous about because
  I have never written real Java before, only theory.

---

## Week 4 (Apr 20 – Apr 26) — Milestone 4 start: JDBC Connection

**What I did**
- This is where it stopped being comfortable. First time writing Java that does
  something real.
- Made a feature branch `feat/jdbc-connection-manager` because the plan and the
  Week 5 session said never to build new work directly on main. Felt like extra
  steps at first but I get why now — main stays clean and working.
- Wrote `DatabaseManager.java` with a `connect()` method and a `main` that prints
  "Connected successfully!".
- Committed `feat: implement JDBC connection manager`.

**Concepts documented**
7. **JDBC is a bridge.** Java does not know how to talk to MySQL on its own. JDBC
   is the API, and `DriverManager.getConnection(url, user, password)` opens the
   connection. The URL format `jdbc:mysql://localhost:3306/qa_test_db` is host,
   port, then database name.
8. **Checked exceptions.** `getConnection` can throw `SQLException` and Java
   forces me to handle it. I wrapped it in try-catch. I did not fully understand
   why some exceptions force this and others do not — noted to come back to it.

**Where I got stuck**
- Spent a whole evening on a connection error before realising MySQL service was
  not even running. I was debugging my code when the problem was the server.
- I just used `e.printStackTrace()` in the catch block because that is what the
  AI example showed. It works but I have a feeling it is not great. (Flagged for
  later — and yes, Week 5 confirmed this is exactly what gets refactored.)

**AI prompt that helped**
> "How do I connect to a local MySQL database using JDBC in Java 17? Please
> explain the try-catch block needed for SQLExceptions."

**Sunday self-check**
- Commits: 1.
- Understood vs copied: honestly, half copied. The connection works but I leaned
  on the AI for the syntax. I understand the shape of it, not every line.
- On pace? A little behind, this took longer than planned.
- Next week: the POJO and reading the CSV.

---

## Week 5 (Apr 27 – May 5) — Milestone 4 finish + Maven

**What I did**
- Created `User.java` as a POJO with `id`, `username`, `expectedStatus`, a
  constructor, and getters. Put it in a `models` package.
- Wrote `DataLoader.java` to read `test-data.csv` line by line with a
  `BufferedReader`, split on commas, and build a list of `User` objects.
- Added `getUserStatus(int userId)` to `DatabaseManager` so Java can query the
  actual status from the DB.
- Then migrated the whole thing to a Maven layout (`src/main/java`,
  `src/test/java`) and wrote `pom.xml` with the MySQL connector and JUnit.
- Commits: `feat: create User POJO for data mapping`,
  `feat: implement CSV data parser`,
  `feat: add dynamic user status query execution`,
  `chore: migrate project to Maven and define pom.xml`.

**Concepts documented**
9. **Encapsulation / POJO.** Private fields with getters. The point is other
   classes cannot reach in and change my data directly. For test data this keeps
   things predictable.
10. **File I/O with BufferedReader.** Reading a file is a stream, line by line.
    `split(",")` turns each line into an array of strings. I learned the hard way
    that array index 0 is the first column, not 1.
11. **Decoupling data from code.** Keeping test cases in a CSV means I can add
    test scenarios without recompiling Java. That is why the loader exists
    instead of hardcoding users.
12. **Maven dependency management.** Instead of downloading JAR files by hand,
    `pom.xml` lists what I need and Maven fetches it. I understand now that this
    is what stops the "works on my machine" problem when I push to GitHub.

**Where I got stuck**
- I built my SELECT query by sticking the userId straight into the string:
  `"SELECT account_status FROM Users WHERE id = " + userId`. It worked in my
  tests so I moved on. (Week 5 session taught me this is a SQL injection risk and
  I should use a `?` placeholder. Noted hard. Did not know that was a real
  vulnerability, I thought it was just a style preference.)
- The Maven folder move was confusing. My imports broke when files moved and I
  did not understand why until I matched the folder path to the package name.

**AI prompt that helped**
> "I understand the theory of Java Encapsulation, but why is it practically
> useful in a QA automation framework to use a POJO instead of just a HashMap or
> an Array to store test data?"

**Sunday self-check**
- Commits: 4 this week. Finally hit the target.
- Understood vs copied: POJO and CSV I understood. Maven I half understood — I
  can make it work but could not set up a `pom.xml` from a blank file yet.
- On pace? Caught back up.
- Next week: JUnit.

---

## Week 6 (May 6 – May 12) — Milestone 5 start: JUnit

**What I did**
- Created `DatabaseValidationTest.java` in `src/test/java` with one `@Test`
  method `testEnvironmentSetup()` that just prints "JUnit is working!" to confirm
  the runner works.
- Committed `test: initialize JUnit framework setup`.

**Concepts documented**
13. **Annotations.** `@Test` is metadata that tells JUnit "this method is a test,
    run it". It is not code that does something by itself, it is a label the
    framework reads.
14. **Why a framework instead of `main`.** My old `main` printed pass/fail to the
    console. The session explained that automated pipelines cannot read console
    text to know if a build failed — they need the pass/fail signal a framework
    like JUnit gives. That made the point of JUnit click for me.

**Where I got stuck**
- Getting IntelliJ to recognise the JUnit import. It was a Maven reload issue.
  Right-click pom.xml, reload, and it resolved.

**Sunday self-check**
- Commits: 1.
- Understood: yes, annotations make sense now.
- On pace? Yes.
- Next week: real assertions.

---

## Week 7 (May 13 – May 19) — Milestone 5 finish: Assertions

**What I did**
- Added `validateUserStatusUpdate()`. It loads the users from the CSV, takes the
  first one, gets their expected status, queries the actual status from the DB
  with `getUserStatus`, and asserts they are equal.
- Tested it both ways: it passed when the DB had ACTIVE, and when I manually
  changed the DB user to SUSPENDED it FAILED and told me the exact mismatch.
  Seeing it fail on purpose was the moment the whole project made sense.
- Committed `test: implement data-driven JUnit assertions for status validation`.

**Concepts documented**
15. **assertEquals(expected, actual).** If they match the test passes silently.
    If not, JUnit throws an AssertionError and reports both values. The message I
    added ("User status did not match database state!") shows up when it fails,
    which makes debugging faster.
16. **Data-driven testing.** The test logic is fixed but the data comes from the
    CSV. Same test, different rows. This is the core idea I will reuse in every
    project after this.

**Where I am now (and what's next)**
- The engine works end to end: CSV in, DB queried, assertion checked.
- But I know my code is not clean. The credentials are plain strings, I never
  close my connections, I use `printStackTrace` everywhere, and there is that
  SQL injection issue in `getUserStatus`. The Week 5 session showed me what
  "good" looks like (Appendix B) and I have not done the refactor yet.
- **Next milestone (M6):** refactor `DatabaseManager` (constants, try-with-
  resources, parameterized query, real error messages) and write the proper
  README. After that I run Prompt #6 (Code Review) on my own code, then Prompt #7
  and #8.

**Sunday self-check**
- Commits: 1.
- Understood vs copied: the assertion and data-driven idea, fully understood.
- On pace? Yes, the build part is essentially done — polish remains.
- One thing to figure out: how `try-with-resources` actually closes things
  automatically. I want to understand it before I just paste the fix.

---

## Running tally

- **Commits so far:** 10 (3 on `main`, 7 on `feat/jdbc-connection-manager`).
- **Milestones complete:** M1–M5. M6 (refactor + README) still to do.
- **Concepts documented:** 16.
- **Honest state of the code:** It works. It is not clean yet. That is the next
  milestone, and I now know exactly what needs fixing because of the Week 5
  session.
