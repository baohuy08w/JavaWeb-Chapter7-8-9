# Hungngu – Chapter 7, 8, 9 practice (adapted)

This is an **independent copy** adapted from the supplied `baitapchap7-8-9-main.zip` for the original Hungngu learning environment. It does **not** overwrite the existing Hungngu project.

## Requirements
- Java 21; Maven 3.9+; Apache Tomcat 10.1 (Jakarta Servlet 6.0).
- Run `mvn clean package` and deploy `target/Hungngu-Chap7-8-9.war` to Tomcat `webapps`.
- Open `http://localhost:8080/Hungngu-Chap7-8-9/`.
- Entry points: `/emailList`, `/download`, `/loadProducts`.

## Changes made
1. Adjusted Maven and Docker image versions from Java 25 to Java 21.
2. Changed the WAR/project name to avoid replacing `Hungngu.war`.
3. Standardized Survey form parameter names to the user's previous exercise: `firstName`, `lastName`, `email`, `dateOfBirth`, `heardFrom`, `announcements`, `emailUpdates`, `contactVia`.
4. Restored the simple teal-and-grey Murach-style Survey layout, without the other project's card/shadow-heavy design.
5. Kept the Cart and Download exercise classes, mappings, cookie/session handling and supplied assets unchanged.

## Notes / things not changed
- Survey data is stored via `UserIO` into `WEB-INF/EmailList.txt` and accessed using `ServletContext.getRealPath()`. This is only a classroom approach; writing inside a deployed WAR may fail, and Render's filesystem is not persistent. Do not rely on it for production data storage.
- The original `UserIO` persists only first name, last name and email; DOB and Survey preferences are kept in the current HTTP session. This behavior is unchanged.
- Some JSPs display user input via EL without explicit output escaping; they are for exercises, not production. Input validation, HTML escaping and secure data storage are needed before real-world deployment.
- Existing `@WebServlet` annotations are retained rather than changing mappings to `web.xml`.
- Supplied MP3 and logo resources remain untouched.

## Before publishing
Verify all three features on localhost first. This project has **not** been built or runtime-tested in the user's Windows/Tomcat environment and has not been pushed to GitHub/Render.
