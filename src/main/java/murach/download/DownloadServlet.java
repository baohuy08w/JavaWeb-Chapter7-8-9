package murach.download;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import murach.business.Product;
import murach.business.User;
import murach.data.ProductIO;
import murach.data.UserIO;
import murach.util.CookieUtil;

@WebServlet("/download")
public class DownloadServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        request.setCharacterEncoding("UTF-8");
        ServletContext sc = getServletContext();

        String action = request.getParameter("action");
        if (action == null) {
            action = "viewAlbums";
        }

        String url;
        if (action.equals("viewAlbums")) {
            url = "/download/index.jsp";
        } else if (action.equals("checkUser")) {
            url = checkUser(request, response);
        } else if (action.equals("viewCookies")) {
            url = "/download/view_cookies.jsp";
        } else if (action.equals("deleteCookies")) {
            url = deleteCookies(request, response);
        } else {
            url = "/download/index.jsp";
        }

        sc.getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        request.setCharacterEncoding("UTF-8");
        ServletContext sc = getServletContext();

        String action = request.getParameter("action");
        String url = "/download/index.jsp";
        if ("registerUser".equals(action)) {
            url = registerUser(request, response);
        }

        sc.getRequestDispatcher(url).forward(request, response);
    }

    private String checkUser(HttpServletRequest request, HttpServletResponse response) {
        String productCode = request.getParameter("productCode");
        if (productCode == null || productCode.isEmpty()) {
            return "/download/index.jsp";
        }

        ServletContext sc = getServletContext();
        String productPath = sc.getRealPath("/WEB-INF/products.txt");
        Product product = ProductIO.getProduct(productCode, productPath);
        if (product == null) {
            return "/download/index.jsp";
        }

        HttpSession session = request.getSession();
        session.setAttribute("product", product);

        User user = (User) session.getAttribute("user");
        if (user == null) {
            Cookie[] cookies = request.getCookies();
            String emailAddress = CookieUtil.getCookieValue(cookies, "userEmail");

            if (emailAddress == null || emailAddress.isEmpty()) {
                return "/download/register.jsp";
            }

            String path = sc.getRealPath("/WEB-INF/EmailList.txt");
            user = UserIO.getUser(emailAddress, path);
            if (user == null) {
                user = new User("", "", emailAddress);
            }
            session.setAttribute("user", user);
        }

        return "/download/" + product.getCode() + "_download.jsp";
    }

    private String registerUser(HttpServletRequest request, HttpServletResponse response) {
        String email = request.getParameter("email");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");

        User user = new User(firstName, lastName, email);

        ServletContext sc = getServletContext();
        String path = sc.getRealPath("/WEB-INF/EmailList.txt");
        UserIO.add(user, path);

        HttpSession session = request.getSession();
        session.setAttribute("user", user);

        Cookie emailCookie = new Cookie("userEmail", safeCookieValue(email));
        emailCookie.setMaxAge(60 * 60 * 24 * 365 * 3); // 3 years
        emailCookie.setPath("/");
        response.addCookie(emailCookie);

        Cookie firstNameCookie = new Cookie("firstNameCookie", safeCookieValue(firstName));
        firstNameCookie.setMaxAge(60 * 60 * 24 * 365 * 3);
        firstNameCookie.setPath("/");
        response.addCookie(firstNameCookie);

        Product product = (Product) session.getAttribute("product");
        if (product == null) {
            return "/download/index.jsp";
        }
        return "/download/" + product.getCode() + "_download.jsp";
    }

    private String deleteCookies(HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                cookie.setMaxAge(0);
                cookie.setPath("/");
                response.addCookie(cookie);
            }
        }
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.removeAttribute("user");
        }
        return "/download/delete_cookies.jsp";
    }

    private String safeCookieValue(String value) {
        if (value == null) {
            return "";
        }
        String trimmed = value.trim();
        for (int i = 0; i < trimmed.length(); i++) {
            char ch = trimmed.charAt(i);
            if (ch <= 0x20 || ch >= 0x7F || ch == '"' || ch == ',' || ch == ';' || ch == '\\') {
                return URLEncoder.encode(trimmed, StandardCharsets.UTF_8);
            }
        }
        return trimmed;
    }
}
