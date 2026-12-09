# Portfolio Selenium Tests

Automated UI test suite for my QA portfolio site: **https://nikhl098.github.io/**

Java 17, Selenium WebDriver 4.41.0 and TestNG 7.7.1. Ten tests, all passing. Clone the repo and run `mvn test`.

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

- **Java 17** (`maven.compiler.release` 17)
- **Selenium WebDriver 4.41.0** (`selenium-java`)
- **TestNG 7.7.1**, run by Maven Surefire 3.2.5
- **Google Chrome**; Selenium Manager downloads the matching ChromeDriver automatically, so there is no driver to install

## Project layout

| Path | Purpose |
|---|---|
| `pom.xml` | Maven build: the two dependencies and the Surefire setup that runs `PortfolioTest` |
| `src/test/java/org/BasicsOfTestng/PortfolioTest.java` | The automated suite |
| `MANUAL_TEST_CASES.md` | 20 manual test cases for the same site, with steps and expected results |

## How to run

### Maven

```bash
git clone https://github.com/Nikhl098/portfolio-selenium-tests.git
cd portfolio-selenium-tests
mvn test
```

Surefire is configured to run `PortfolioTest`, so `mvn test` executes all ten tests. A passing run ends with `Tests run: 10, Failures: 0, Errors: 0, Skipped: 0` and `BUILD SUCCESS`. Chrome has to be installed on the machine; nothing else needs setting up.

### Eclipse

1. **File > Import > Existing Maven Projects** and pick the cloned folder.
2. Right-click `PortfolioTest.java` and choose **Run As > TestNG Test**.

## Notes

- Every test gets a fresh Chrome window and navigates to the site in `@BeforeMethod`, and `@AfterMethod` quits the browser, so the tests do not depend on each other.
- The contact form does not post to a server. It builds a `mailto:` link that opens the visitor's email app with the message pre-filled. The test fills the fields, submits, and checks that the page itself is unchanged instead of waiting for a confirmation page. It clicks with JavaScript because the site's scroll-reveal animation can intercept a normal click.
- SLF4J (`StaticLoggerBinder`) and CDP version warnings in the console are harmless warnings from Selenium, not failures.

## Result

10/10 passing, December 2026, Chrome on Windows.
