# Manual Test Cases: Portfolio Website

- **Application under test:** https://nikhl098.github.io/
- **Prepared by:** Nikhil Pratap Singh
- **Date:** December 2026
- **Browser:** Google Chrome (Windows), latest stable
- **Environment:** Production (GitHub Pages)

These cases cover the same site the Selenium suite automates, plus the areas a script cannot judge: content, animation behaviour, responsive layout and what happens with invalid input.

| ID | Title | Steps | Expected result |
|---|---|---|---|
| TC-01 | Page load and title | 1. Open https://nikhl098.github.io/ 2. Look at the browser tab | Page loads without errors in under 3 seconds. Tab title is "Nikhil Pratap Singh — QA Tester". |
| TC-02 | Navigation links present | 1. Open the homepage 2. Inspect the top navigation | Five links are visible in order: Home, About, Projects, Skills, Contact. Each one points to an in-page anchor (`#home`, `#about`, `#projects`, `#skills`, `#contact`). |
| TC-03 | Anchor navigation and scroll spy | 1. Click Projects 2. Then click Contact 3. Scroll back to the top | URL gains `#projects`, then `#contact`. The matching section scrolls into view. The active link is highlighted as you scroll. |
| TC-04 | Hero section content | 1. Open the homepage 2. Read the hero block | `h1` reads "Manual & Automation QA Tester". Tagline, "View My Work" and "Download Resume" buttons and the portrait card all render. No overlapping text. |
| TC-05 | Hero typing animation | 1. Watch the typed line in the hero for 15 seconds | The line cycles through four phrases (manual testing, API testing with Postman, Selenium automation, bug reports) and never leaves a half-broken layout. |
| TC-06 | Sticky nav and scroll progress | 1. Scroll down the page slowly | A progress bar at the top fills as the page scrolls. The navigation gets a solid background after the first 40px so links stay readable over content. |
| TC-07 | About section content | 1. Click About 2. Read the section | Bio is readable, facts match reality (role, location Delhi NCR, immediate joiner, education), no placeholder text or lorem ipsum. |
| TC-08 | Projects grid | 1. Click Projects 2. Count the cards | 11 project cards render, each with a project ID (PRJ-01 onwards), a category tag, a title, a one-line result and a "View details" link. |
| TC-09 | Project detail page | 1. Click the PRJ-01 Swag Labs card 2. Read the page 3. Use browser back | The detail page `swag-labs.html` opens with the same project title and its test cases/defects. Back returns to the projects section of the homepage. |
| TC-10 | Skills section | 1. Click Skills 2. Read each group | Skills are grouped (QA core, Tools & process, Automation, Testing types, Techniques & artifacts). Every item shows its level tag. No item is cut off. |
| TC-11 | Resume download | 1. Click "Download Resume" in the hero 2. Repeat with "Download resume" in the contact section | Both open `Nikhil_Pratap_Singh_QA_Resume.pdf`. The PDF opens or downloads and shows the current resume, not a cached older copy. |
| TC-12 | LinkedIn link | 1. Click the LinkedIn link in the contact section | Opens `linkedin.com/in/nikhil-pratap-singh-a24483264` in a new tab, on the correct profile. |
| TC-13 | GitHub link | 1. Click the GitHub link in the contact section | Opens `github.com/Nikhl098` in a new tab, on the correct profile. |
| TC-14 | Email link | 1. Click the email address in the contact section | The default mail app opens a new message to nikhilpsing@gmail.com with the subject "Junior QA role for Nikhil" pre-filled. |
| TC-15 | Contact form field entry | 1. Enter a name, email, company, message 2. Open the Regarding dropdown | Every field accepts and keeps the typed value. The dropdown offers exactly four options: Junior QA role, Manual Tester role, Internship, Something else. |
| TC-16 | Contact form submit | 1. Fill all fields 2. Pick a Regarding option 3. Click "Open in email app" | The email app opens with subject "&lt;Regarding&gt; - &lt;Name&gt;" and a body containing the name, email, company and message. The site stays open behind it; nothing is lost from the form. |
| TC-17 | Contact form empty submit (negative) | 1. Leave all fields empty 2. Click "Open in email app" | Expected: the form blocks the submit and marks the required fields. Actual (Dec 2026): no inline validation exists, so the mail app opens with an empty body. Logged as a known gap. |
| TC-18 | Images load | 1. Load the homepage 2. Scroll through every section | All images load, including the portrait and the project card artwork. No broken-image icon or empty frame appears. |
| TC-19 | Mobile layout (390 x 844) | 1. Open the site in device mode at 390x844 2. Scroll through every section | No horizontal scrolling. All five nav links stay visible and tappable. Cards and text stack in a single column without overlap. |
| TC-20 | Footer | 1. Scroll to the bottom of the homepage | Footer shows the copyright line, the email, LinkedIn and GitHub links and the resume link. All of them work and point to the right places. |

## Out of scope

- Backend or database behaviour: the site is static and the contact form hands off to the visitor's email app.
- Cross-browser matrix: only Chrome was tested by hand; the automated suite also runs on Chrome.
- Load and performance testing beyond a basic first-load check.
