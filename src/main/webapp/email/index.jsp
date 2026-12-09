<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/email.css">
</head>

<body>
    <main>
        <img src="${pageContext.request.contextPath}/images/logo.jpg" alt="Murach Logo" width="110">

        <header>
            <h1>Survey</h1>
            <p>If you have a moment, we'd appreciate it if you would fill out this survey.</p>
        </header>

        <form action="${pageContext.request.contextPath}/emailList" method="post">
            <input type="hidden" name="action" value="add">

            <!-- Personal information -->
            <section>
                <h2>Your information:</h2>

                <div class="form-row">
                    <label for="firstName">First Name</label>
                    <input type="text" id="firstName" name="firstName" value="${user.firstName}" required>
                </div>

                <div class="form-row">
                    <label for="lastName">Last Name</label>
                    <input type="text" id="lastName" name="lastName" value="${user.lastName}" required>
                </div>

                <div class="form-row">
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" value="${user.email}" required>
                </div>

                <div class="form-row">
                    <label for="dateOfBirth">Date of Birth</label>
                    <input type="date" id="dateOfBirth" name="dateOfBirth" value="${user.dateOfBirth}">
                </div>
            </section>

            <!-- Referral source -->
            <section>
                <h2>How did you hear about us?</h2>

                <div class="radio-group">
                    <label><input type="radio" name="heardFrom" value="Search engine" ${empty survey or survey.source == 'Search engine' ? 'checked' : ''}> Search engine</label>
                    <label><input type="radio" name="heardFrom" value="Word of mouth" ${survey.source == 'Word of mouth' ? 'checked' : ''}> Word of mouth</label>
                    <label><input type="radio" name="heardFrom" value="Social Media" ${survey.source == 'Social Media' ? 'checked' : ''}> Social Media</label>
                    <label><input type="radio" name="heardFrom" value="Other" ${survey.source == 'Other' ? 'checked' : ''}> Other</label>
                </div>
            </section>

            <!-- Subscription preferences -->
            <section>
                <h2>Would you like to receive announcements about new CDs and special offers?</h2>

                <div class="checkbox-row">
                    <label><input type="checkbox" name="announcements" value="yes" ${survey.receiveAnnouncements ? 'checked' : ''}> YES, I'd like that.</label>
                </div>

                <div class="checkbox-row">
                    <label><input type="checkbox" name="emailUpdates" value="yes" ${survey.receiveOffers ? 'checked' : ''}> YES, please send me email announcements.</label>
                </div>

                <div class="contact-row">
                    <label for="contactVia">Please contact me by:</label>
                    <select id="contactVia" name="contactVia">
                        <option value="Email or postal mail" ${survey.contactMethod == 'Email or postal mail' ? 'selected' : ''}>Email or postal mail</option>
                        <option value="Email only" ${survey.contactMethod == 'Email only' ? 'selected' : ''}>Email only</option>
                        <option value="Postal mail only" ${survey.contactMethod == 'Postal mail only' ? 'selected' : ''}>Postal mail only</option>
                    </select>
                </div>
            </section>

            <input type="submit" value="Submit">
        </form>

        <p><a href="${pageContext.request.contextPath}/">Home</a></p>
    </main>
</body>
</html>
