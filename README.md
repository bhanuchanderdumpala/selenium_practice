Selenium + TestNG + Cucumber Sample Framework

Quick start
-----------

Requirements:
- JDK 17
- Maven
- Google Chrome installed on the system (version X)

Run tests from command line (project root):

PowerShell example (recommended to clear outdated drivers before first run):

1) Clear WebDriverManager cache (force a fresh driver download):

```powershell
Remove-Item -Recurse -Force $env:USERPROFILE + '\.cache\selenium\chromedriver\*'
```

2) Run tests (normal):

```powershell
mvn clean test
```

3) If ChromeDriver/Chrome mismatch occurs, explicitly request a matching driver version (example):

```powershell
mvn test -DchromeDriverVersion=142.0.7444.0
```

(Replace the version above with the exact chromedriver version that matches your Chrome.)

Alternative: Manually download a compatible chromedriver and set the system property before running:

```powershell
$mypath = 'C:\tools\chromedriver.exe'
$mavenCmd = 'mvn test -Dwebdriver.chrome.driver=' + $mypath
Invoke-Expression $mavenCmd
```

Notes and troubleshooting
-------------------------
- If you still see SessionNotCreatedException complaining about mismatched ChromeDriver/Chrome versions, verify your Chrome binary version and download the corresponding ChromeDriver.
- You can run tests headless by passing -Dheadless=true to Maven.

Files of interest
-----------------
- `src/main/java/com/orangehrm/base/BaseTest.java` — WebDriver setup/teardown and configuration flags
- `src/main/java/com/orangehrm/pages/*` — Page Objects (LoginPage, DashboardPage, HeaderMenuPage)
- `src/test/java/com/orangehrm/steps/LoginLogoutSteps.java` — Cucumber step definitions
- `src/test/java/com/orangehrm/runners/TestNGCucumberRunner.java` — TestNG Cucumber runner
- `src/test/resources/features/login_logout.feature` — Feature file

If you'd like, I can:
- Add explicit waits for each page element to make tests more robust.
- Use ThreadLocal WebDriver for parallel runs.
- Add screenshots-on-failure and better logging.


