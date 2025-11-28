Test summary and results

Where the test summary is written
- A TestNG listener `TestSummaryListener` writes a short text summary to:

  target/test-summary.txt

  This file contains a one-line summary like:

    Tests run: 5, Passed: 5, Failures: 0, Skipped: 0

  and lists the passed / failed / skipped test method names.

How to run tests and produce the summary
1) Run the test suite with Maven from the project root (this will execute TestNG tests and trigger the listener):

```powershell
mvn clean test
```

2) After the run completes successfully, open the file:

```powershell
notepad target\test-summary.txt
```

or use the helper script below to print it to the console.

Helper script to print the summary
- A small PowerShell script lives at `scripts\show-test-summary.ps1`. It prints the summary file if it exists.

Example usage:

```powershell
# run tests
mvn clean test
# show summary
.\scripts\show-test-summary.ps1
```

Notes and troubleshooting
- If `target/test-summary.txt` does not exist after a test run, check Maven output to ensure tests executed and the listener was invoked. The listener is registered on `BaseTest` using `@Listeners(com.orangehrm.tests.listeners.TestSummaryListener.class)`.
- The listener prints the summary to the console as well as writes the summary file. Look for a line like:

  Test summary written to: E:\SampleCodeBase\Demo2\target\test-summary.txt

- If you run tests via IntelliJ or another runner, ensure TestNG runs the same suite so the listener executes.


