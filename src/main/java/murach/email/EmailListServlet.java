package murach.email;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import murach.business.Survey;
import murach.business.User;
import murach.data.UserIO;

@WebServlet(urlPatterns = {"/emailList", "/survey"})
public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        ServletContext sc = getServletContext();
        HttpSession session = request.getSession();

        String action = request.getParameter("action");
        if (action == null) {
            action = "join";
        }

        Date currentDate = new Date();
        request.setAttribute("currentDate", currentDate);

        String path = sc.getRealPath("/WEB-INF/EmailList.txt");

        String url;
        if (action.equals("add")) {
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            String dateOfBirth = request.getParameter("dateOfBirth");

            String source = request.getParameter("heardFrom");
            boolean receiveAnnouncements = request.getParameter("announcements") != null;
            boolean receiveOffers = request.getParameter("emailUpdates") != null;
            String contactMethod = request.getParameter("contactVia");

            User user = new User(firstName, lastName, email, dateOfBirth);
            Survey survey = new Survey(source, receiveAnnouncements, receiveOffers, contactMethod);
            UserIO.add(user, path);

            session.setAttribute("user", user);
            session.setAttribute("survey", survey);
            ArrayList<User> users = UserIO.getUsers(path);
            session.setAttribute("users", users);

            url = "/email/thanks.jsp";
        } else {
            url = "/email/index.jsp";
        }

        if (session.getAttribute("users") == null) {
            session.setAttribute("users", UserIO.getUsers(path));
        }

        sc.getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
