# Portfolio Selenium Tests

Automated UI test suite for my QA portfolio site: **https://nikhl098.github.io/**

Written in Java with Selenium WebDriver and TestNG. 10 tests, all passing.

The same site also has a set of manual test cases in [MANUAL_TEST_CASES.md](MANUAL_TEST_CASES.md), so the project shows both sides of testing: checks written by hand, and the repeatable suite below.

## What the suite covers

| # | Test method | What it checks |
|---|---|---|
| 1 | `titleTest` | Browser tab title contains "Nikhil Pratap Singh" and "QA" |
| 2 | `heroHeadingTest` | Hero `h1` contains "QA Tester" |
| 3 | `navLinksTest` | Navigation has exactly 5 links and every one is an in-page anchor |
| 4 | `sectionsVisibleTest` | All five sections (`home`, `about`, `projects`, `skills`, `contact`) are displayed |
| 5 | `navClickTest` | Clicking the Projects link updates the URL to `#projects` and shows the section |
| 6 | `projectsCountTest` | The Projects grid renders at least 10 project cards |
| 7 | `resumeLinkTest` | The resume link points to `Nikhil_Pratap_Singh_QA_Resume.pdf` |
| 8 | `socialLinksTest` | LinkedIn and GitHub links point to the right profiles |
| 9 | `brokenImagesTest` | No image on the page is broken (checked in the browser with JavaScript) |
| 10 | `contactFormTest` | Contact form fields accept input and the submit button works |

## Tech stack

- **Java** (JDK 17)
- **Selenium WebDriver 4.41.0** (`selenium-java`)
- **TestNG 7.7.1**
- **Google Chrome** on Windows; ChromeDriver is resolved automatically by Selenium Manager, so no driver download is needed

## Files

| File | Purpose |
|---|---|
| `PortfolioTest.java` | The automated suite (package `org.BasicsOfTestng`) |
| `MANUAL_TEST_CASES.md` | 20 manual test cases for the same site, with steps and expected results |

## How to run

### Eclipse (how I run it)

1. Create or import a Maven project with JDK 17.
2. Add the two dependencies to `pom.xml`:

```xml
<dependency>
  <groupId>org.seleniumhq.selenium</groupId>
  <artifactId>selenium-java</artifactId>
  <version>4.41.0</version>
</dependency>
<dependency>
  <groupId>org.testng</groupId>
  <artifactId>testng</artifactId>
  <version>7.7.1</version>
</dependency>
```

3. Put `PortfolioTest.java` in `src/test/java/org/BasicsOfTestng/`.
4. Right-click the file and choose **Run As > TestNG Test**.

### Command line

With the same dependencies in a Maven project, run:

```bash
mvn test
```

Surefire picks up any class whose name ends in `Test`.

## Notes

- Every test gets a fresh Chrome window and navigates to the site in `@BeforeMethod`, and `@AfterMethod` quits the browser, so the tests do not depend on each other.
- The contact form does not post to a server. It builds a `mailto:` link that opens the visitor's email app with the message pre-filled. The test fills the fields, submits, and checks that the page itself is unchanged instead of waiting for a confirmation page. It clicks with JavaScript because the site's scroll-reveal animation can intercept a normal click.
- SLF4J (`StaticLoggerBinder`) and CDP version warnings in the console are harmless warnings from Selenium, not failures.

## Result

10/10 passing, December 2026, Chrome on Windows.
