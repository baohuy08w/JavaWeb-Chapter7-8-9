<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/email.css">
</head>

<body>
    <main>
    <img src="${pageContext.request.contextPath}/images/logo.jpg" alt="logo murach">
    <h1>Thanks for joining our email list</h1>

        <p>Here is the information that you entered:</p>

        <dl class="card">
            <dt>First Name:</dt>
            <dd>${sessionScope.user.firstName}</dd>

            <dt>Last Name:</dt>
            <dd>${sessionScope.user.lastName}</dd>

            <dt>Email:</dt>
            <dd>${sessionScope.user.email}</dd>

            <dt>Date of Birth:</dt>
            <dd>${sessionScope.user.dateOfBirth}</dd>

            <dt>Heard about us:</dt>
            <dd>${sessionScope.survey.source}</dd>

            <dt>Announcements:</dt>
            <dd>${sessionScope.survey.receiveAnnouncements ? 'Yes' : 'No'}</dd>

            <dt>Special Offers:</dt>
            <dd>${sessionScope.survey.receiveOffers ? 'Yes' : 'No'}</dd>

            <dt>Contact method:</dt>
            <dd>${sessionScope.survey.contactMethod}</dd>
        </dl>

        <p>This email address was added to our list on ${requestScope.currentDate}</p>

        <p>The first address on our list is ${sessionScope.users[0].email}<br>
           The second address on our list is ${sessionScope.users[1].email}</p>

        <p>For customer service, contact ${initParam.custServEmail}</p>

        <p class="note">To enter another email address, click on the Back
           button in your browser or the Return button shown below.</p>

        <form action="${pageContext.request.contextPath}/emailList" method="get">
            <input type="hidden" name="action" value="join">
            <input type="submit" value="Return">
        </form>

        <p><a href="${pageContext.request.contextPath}/">Home</a></p>
    </main>
</body>
</html>
